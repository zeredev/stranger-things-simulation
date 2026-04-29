
package Recursos;

import Localizaciones.Zona;
import Localizaciones.Sotano;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicInteger;
import Entidades.Nino;
import Eventos.GeneradorEventos;
import java.util.concurrent.BrokenBarrierException;


/**
 *
 * @author zerep
 */
public class Portal {
    private String nombrePortal;
    private int capacidadPortal;
    private Zona zonaDestino;
    private CyclicBarrier formarGrupo;
    private Semaphore prioridadPaso;
    private AtomicInteger ninosVolviendoUpsideDown;
    
    public Portal(String nombrePortal, Zona zonaDestino, int capacidadPortal){
        this.nombrePortal = nombrePortal;
        this.capacidadPortal = capacidadPortal;
        this.zonaDestino = zonaDestino;
        this.formarGrupo = new CyclicBarrier(capacidadPortal);
        this.prioridadPaso = new Semaphore(1,true);
        this.ninosVolviendoUpsideDown = new AtomicInteger(0);
    }
    
    public void pasarAlUpsideDown(Nino n){
        try{
            while (GeneradorEventos.isHayApagon()) {
            Thread.sleep(500); // Espera a que vuelva la luz
            }
            formarGrupo.await();
            System.out.println("Capacidad para cruzar el portal (" + capacidadPortal + ") alcanzada");
            while(ninosVolviendoUpsideDown.get() > 0){
                Thread.sleep(50);
            }
            prioridadPaso.acquire();
            Thread.sleep(995 + (int)(Math.random()*11));
            prioridadPaso.release();
            zonaDestino.entrarZona(n);
        }catch(InterruptedException | BrokenBarrierException e){
            System.out.println("El portal" + nombrePortal + "ha colapsado");
        }
    }
    
    public void volverAHawkins(Nino n, Zona zonaDeSalida, Zona zonaDestino ){
        try{
            while (GeneradorEventos.isHayApagon()) {
            Thread.sleep(500); // Espera a que vuelva la luz
            }
            zonaDeSalida.salirZona(n);
            System.out.println("Intentando volver a Hawkins");
            ninosVolviendoUpsideDown.getAndIncrement();
            prioridadPaso.acquire();
            System.out.println("Niño Volviendo");
            Thread.sleep(995 + (int)(Math.random()*11));
            ninosVolviendoUpsideDown.getAndDecrement();
            prioridadPaso.release();
            zonaDestino.entrarZona(n);    
        }catch(InterruptedException e){
            System.out.println("El niño ha tenido problemas cruzando");
        }
    }
    
    public String getNombrePortal(){
        return nombrePortal;
    }
    
    public int getCapacidadPortal(){
        return capacidadPortal;
    }
    
    public Zona getZonaDestino(){
        return zonaDestino;
    }  
}
