
package Localizaciones;

import Recursos.Portal;
import Entidades.Nino;
import Recursos.RegistroHawkins;
import java.util.ArrayList;

/**
 *
 * @author zerep
 */
public class Sotano extends Zona{
    private ArrayList<Portal> portales;
    private RegistroHawkins registro;
    
    public Sotano(String nombreZona, RegistroHawkins registro, ArrayList<Portal> portales){
        super(nombreZona);
        this.registro = registro;
        this.portales = portales;
    }
    
    public Portal getPortalAleatorio(){
        if(portales != null && !portales.isEmpty()){
            int indiceAleatorio = (int) (Math.random()* portales.size());
            return portales.get(indiceAleatorio);
        } 
        return null;
    }
    
    public void preparseParaSalir(Nino n){
        try{
            entrarZona(n);
            registro.escribirFichero(n + " se esta preparando para cruzar el portal");
            Thread.sleep(1000 + (int)(Math.random()*1001));
            salirZona(n);
        }catch(InterruptedException e){
            System.out.println("Algo salió mal all cruzar el portal");
        }
    }
}
