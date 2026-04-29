
package Mundos;

import Localizaciones.Zona;
import Localizaciones.Sotano;
import Recursos.Portal;
import Recursos.RegistroHawkins;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/**
 *
 * @author zerep
 */
public class Hawkins {
    private Zona callePrincipal;
    private Zona radioWSQK;
    private Sotano sotanoByers;
    private AtomicInteger sangreVecnaRecolectada;
    
    public Hawkins(RegistroHawkins registro, ArrayList<Portal> portales){
    this.callePrincipal = new Zona("Calle Principal");
    this.radioWSQK = new Zona("Radio WSQK");
    this.sotanoByers = new Sotano("Sotano Byers", registro, portales);
    this.sangreVecnaRecolectada = new AtomicInteger(0);
    }
    
    public Zona getCallePrincipal(){
        return callePrincipal;
    }
    
    public Zona getRadioWSQK(){
        return radioWSQK;
    }
    
    public Sotano getSotanoByers(){
        return sotanoByers;
    }
    
    public void depositarSangre(int veces){
        for(int i = 0; i < veces; i++){
            sangreVecnaRecolectada.getAndIncrement();
        }
    }
    
    public int getSangreRecolectada(){
        return sangreVecnaRecolectada.get();
    }
}


