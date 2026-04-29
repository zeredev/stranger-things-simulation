
package Localizaciones;

import java.util.ArrayList;
import Entidades.Nino;
import Entidades.Demogorgon;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 *
 * @author zerep
 */

public class Zona{
    private String nombreZona;
    private CopyOnWriteArrayList<Nino> ninosEnZona;
    private ArrayList<Demogorgon> demogorgonsEnZona;
	
    public Zona(String nombreZona){
        this.nombreZona = nombreZona;
	this.ninosEnZona = new CopyOnWriteArrayList<>();
        this.demogorgonsEnZona = new ArrayList<>();
    } 
    
    public synchronized void entrarZona(Nino n){
        ninosEnZona.add(n);
    }
	
    public synchronized void salirZona(Nino n){ 
        ninosEnZona.remove(n);
    }
	
    public synchronized int getNinosEnZona(){
        return ninosEnZona.size();
    }
	
    public synchronized int getDemogorgonsEnZona(){
        return demogorgonsEnZona.size();
    }
        
    public synchronized void entrarZona(Demogorgon d){
        demogorgonsEnZona.add(d);
    }
	
    public synchronized void salirZona(Demogorgon d){
        demogorgonsEnZona.remove(d);
    }
	
    public synchronized String getNombreZona(){
        return nombreZona;
    }
        
    public synchronized Nino cazarPresa(){
        if (ninosEnZona.isEmpty()) {
            return null; 
        }
        int indice = (int) (Math.random() * ninosEnZona.size());
        try {
            return ninosEnZona.get(indice);
        }catch (IndexOutOfBoundsException e){
            return null;
        }
    }
    
    public synchronized String obtenerIdsPresentes() {
        // Si la zona está vacía, devolvemos un texto en blanco
        if (ninosEnZona.isEmpty() && demogorgonsEnZona.isEmpty()) {
            return "";
        }
        
        StringBuilder sb = new StringBuilder();
        
        // 1. Recorremos los niños y los añadimos
        for (Nino n : ninosEnZona) {
            sb.append(n.getIdNino()).append(", ");
        }
        
        // 2. Recorremos los Demogorgons y los añadimos (solo útil en el Upside Down)
        for (Demogorgon d : demogorgonsEnZona) {
            sb.append(d.getIdDemogorgon()).append(", ");
        }
        
        // 3. Limpieza: Al terminar, el texto tendrá una coma y un espacio al final que sobran.
        // Ejemplo: "N0001, N0002, " -> Lo cortamos para que quede "N0001, N0002"
        String resultado = sb.toString();
        if (resultado.endsWith(", ")) {
            resultado = resultado.substring(0, resultado.length() - 2);
        }
        
        return resultado;
    }
}
