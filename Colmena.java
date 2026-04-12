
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
public class Colmena extends Zona{
    private AtomicInteger contadorCapturas;
    private AtomicInteger idSiguienteDemogorgon;
    private RegistroHawkins registro;
    private UpsideDown upsideDown;
    
    public Colmena(String nombreZona, RegistroHawkins registro, UpsideDown upsideDown){
        super(nombreZona);
        this.contadorCapturas = new AtomicInteger(0);
        this.idSiguienteDemogorgon = new AtomicInteger(1);
        this.registro = registro;
        this.upsideDown = upsideDown;       
    }
    
    public synchronized void meterPresa(Nino ninoCapturado){
        super.entrarZona(ninoCapturado);
        int apresamientos = contadorCapturas.incrementAndGet();
        if(apresamientos%8 == 0){
            invocarDemogorgon();
        }
    }   
    
    public void invocarDemogorgon(){
        String numeroDemogorgon = String.format("D%04d", idSiguienteDemogorgon);           
        Demogorgon nuevoDemogorgon = new Demogorgon(numeroDemogorgon, this.registro, this.upsideDown, this);
        nuevoDemogorgon.start();
        idSiguienteDemogorgon.incrementAndGet();
        System.out.println("Se ha generado un nuevo Demogorgon: " + numeroDemogorgon);
    }
}
