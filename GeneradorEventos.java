/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Eventos;


import Mundos.*;
import Recursos.RegistroHawkins;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 *
 * @author zerep
 */
public class GeneradorEventos extends Thread{
    private static AtomicBoolean hayTormenta;
    private static AtomicBoolean hayApagon;
    private static AtomicBoolean redMentalActiva;
    private static AtomicBoolean intervencionEleven;
    
    private Hawkins hawkins;
    private UpsideDown upsideDown;
    private RegistroHawkins registro;
    
    public GeneradorEventos(Hawkins hawkins, UpsideDown upsideDown, RegistroHawkins registro){
        this.hayTormenta = new AtomicBoolean(false);
        this.hayApagon = new AtomicBoolean(false);
        this.redMentalActiva = new AtomicBoolean(false);
        this.intervencionEleven = new AtomicBoolean(false);
        
        this.hawkins = hawkins;
        this.upsideDown = upsideDown;
        this.registro = registro; 
    }
    
    @Override
    public void run(){
        while(true){
            try{
                Thread.sleep(30000 + (int)(Math.random()*30001));
                int eventoSeleccionado = (int) (Math.random()*4);
                switch(eventoSeleccionado){
                    case 0: // Caso del apagon del laboratorio
                        System.out.println("=== SE APAGA EL LABORATORIO ===");
                        apagonLaboratorio();                  
                        break;
                    case 1:// Caso de la tormenta del UpsideDown
                        System.out.println("=== HAY UNA TORMENTA EN EL UPSIDE DOWN ===");
                        tormentaUpsideDown(); 
                        break;
                    case 2:// Caso de la intervención de Eleven 
                        System.out.println("=== ELEVEN INTERVIENE ===");
                        intervencionEleven();                    
                        break;
                    case 3://Caso de la Activación de la Red Mental                   
                        System.out.println("=== EL MINDFLYER HA ACTIVADO LA RED MENTAL ===");
                        redMentalActiva();      
                        break;
                    }            
            }catch(InterruptedException e){
                Thread.currentThread().interrupt();
                registro.escribirFichero("Ha ocurrido un error en la ejecución del Generador de Eventos");
            }
        }
    }
    
    public static boolean isHayTormenta() { return hayTormenta.get(); }
    public static boolean isHayApagon() { return hayApagon.get(); }
    public static boolean isRedMentalActiva() { return redMentalActiva.get(); }
    public static boolean isIntervencionEleven() { return intervencionEleven.get(); }
    
    public void apagonLaboratorio() throws InterruptedException{
        registro.escribirFichero("Ocurre un Apagon en el Laboratorio");
        hayApagon.set(true);
        Thread.sleep(5000 + (int)(Math.random()*5001));
        hayApagon.set(false);
        registro.escribirFichero("La luz vuelve al Laboratorio");
    }
    
    public void tormentaUpsideDown()throws InterruptedException{
        registro.escribirFichero("Ocurre una Tormenta en el Upside Down");
        hayTormenta.getAndSet(true);
        Thread.sleep(5000 + (int)(Math.random()*5001));
        hayTormenta.getAndSet(false);
        registro.escribirFichero("La Tormenta en el Upside Down se ha disipado");
        
    }
    
    public void intervencionEleven()throws InterruptedException{
        registro.escribirFichero("Ocurre la Intervencion de Eleven");
        intervencionEleven.set(true);
        int ninosParaRescatar = hawkins.getSangreRecolectada();
        upsideDown.getColmena().rescateNinos(ninosParaRescatar);
        registro.escribirFichero("La Tormenta en el Upside Down se ha disipado");
    } 
    
    public void redMentalActiva()throws InterruptedException{
        registro.escribirFichero("Ocurre la activacion de la Red Mental");
        redMentalActiva.set(true);
        Thread.sleep(5000 + (int)(Math.random()*5001));
        redMentalActiva.set(false);
        registro.escribirFichero("La Red Mental se ha desconectado");
    }
    
}
