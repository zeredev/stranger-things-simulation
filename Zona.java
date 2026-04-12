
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
	
	public void entrarZona(Nino n){
		ninosEnZona.add(n);
	}
	
	public void salirZona(Nino n){
		ninosEnZona.remove(n);
	}
	
	public int getNinosEnZona(){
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
	
        public String getNombreZona(){
            return nombreZona;
        }
        
	public Nino cazarPresa(){
            if (ninosEnZona.isEmpty()) {
                return null; 
            }
            int indice = (int) (Math.random() * ninosEnZona.size());
            try {
                return ninosEnZona.get(indice);
            } catch (IndexOutOfBoundsException e) {
                return null;
            }
	}
	
	
}
