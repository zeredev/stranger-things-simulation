
package Mundos;

import Localizaciones.Colmena;
import Localizaciones.Zona;
import Recursos.RegistroHawkins;
import java.util.ArrayList;

/**
 *
 * @author zerep
 */
public class UpsideDown {
    private Zona laboratorio;
    private Zona bosque;
    private Zona centroComercial;
    private Zona alcantarillado;
    private Colmena colmena;
    private ArrayList<Zona> zonasUpsideDown;
    
    public UpsideDown(RegistroHawkins registro){
        this.bosque = new Zona("Bosque");
        this.laboratorio = new Zona("Laboratorio");
        this.centroComercial = new Zona("Centro Comercial");
        this.alcantarillado = new Zona("Alcantarillado");
        this.colmena = new Colmena("Colmena", registro, this);
        this.zonasUpsideDown = new ArrayList<>();
        zonasUpsideDown.add(laboratorio);
        zonasUpsideDown.add(bosque);
        zonasUpsideDown.add(centroComercial);
        zonasUpsideDown.add(alcantarillado);
       
    }
    
    public Zona getZonaAleatoria(){
        int numeroSorpresa = (int) (Math.random() * zonasUpsideDown.size());
        return zonasUpsideDown.get(numeroSorpresa);
    }
    
    public Zona getLaboratorio(){
        return laboratorio;
    }
    
    public Zona getBosque(){
        return bosque;
    }
    
    public Zona getCentroComercial(){
        return centroComercial;
    }
    
    public Zona getAlcantarillado(){
        return alcantarillado;
    }
    
    public Colmena getColmena(){
        return colmena;
    }    
    
    public Zona zonaConMasNinos(){
        Zona zonaGanadora = null;
        int maxNinos = -1;
        
        for(Zona zonaActual : zonasUpsideDown){
            int ninosAqui = zonaActual.getNinosEnZona();
            if(ninosAqui > maxNinos){
                maxNinos = ninosAqui;
                zonaGanadora = zonaActual;
            }
        }
        return zonaGanadora; 
    }
}
