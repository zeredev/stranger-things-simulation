
package Localizaciones;

import Entidades.Demogorgon;
import Entidades.Nino;
import Mundos.UpsideDown;
import Recursos.RegistroHawkins;
import java.util.concurrent.atomic.AtomicInteger;


/**
 *
 * @author zerep
 */

public class Colmena extends Zona {
    private AtomicInteger contadorCapturas;
    private AtomicInteger idSiguienteDemogorgon;
    private RegistroHawkins registro;
    private UpsideDown upsideDown;
    
    public Colmena(String nombreZona, RegistroHawkins registro, UpsideDown upsideDown){
        super(nombreZona);
        this.contadorCapturas = new AtomicInteger(0);
        // Ojo: Empezamos en 4 o un número alto si los del Main fueron 1,2,3 
        // para que no se repitan los IDs de los monstruos.
        this.idSiguienteDemogorgon = new AtomicInteger(0); 
        this.registro = registro;
        this.upsideDown = upsideDown;       
    }
    
    public synchronized void meterPresa(Nino ninoCapturado){
        super.entrarZona(ninoCapturado);
        registro.escribirFichero("Niño N" + ninoCapturado.getIdNino() + " ha sido capturado en la colmena");
        
        int apresamientos = contadorCapturas.incrementAndGet();
        if(apresamientos % 8 == 0){
            invocarDemogorgon();
        }
        
        try{
            wait(); // El hilo actual se queda congelado aquí hasta que Eleven haga notify()
            super.salirZona(ninoCapturado);
        }catch(InterruptedException e){
            System.out.println("Ha ocurrido un error en la colmena con una presa");
        }
    }   
    
    public synchronized void invocarDemogorgon(){
        // ¡Añadido el .get() para que no explote el format!
        String numeroDemogorgon = String.format("D%04d", idSiguienteDemogorgon.get());           
        Demogorgon nuevoDemogorgon = new Demogorgon(numeroDemogorgon, this.registro, this.upsideDown, this);
        registro.escribirFichero("Se ha generado un nuevo Demogorgon: " + numeroDemogorgon);
        nuevoDemogorgon.start();
        idSiguienteDemogorgon.incrementAndGet();  
    }
    
    public synchronized void rescateNinos(int cantidadNinos){
        int ninosAtrapados = super.getNinosEnZona();
        int ninosLiberados = Math.min(ninosAtrapados, cantidadNinos);
        
        if(ninosLiberados > 0){
            registro.escribirFichero("Eleven va a rescatar a " + ninosLiberados + " atrapados en la colmena");
            for(int i = 0; i < ninosLiberados; i++){
                notify(); // Despierta a 1 niño por cada iteración
            }
        }else{
            registro.escribirFichero("No se ha podido rescatar a ningun niño");
        }
    }
    
    public synchronized int getNinosAtrapados(){
        return super.getNinosEnZona();
    }
}
