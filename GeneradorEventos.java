/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Eventos;

import Localizaciones.Colmena;
import java.util.concurrent.atomic.AtomicBoolean;
import Mundos.*;
import Recursos.RegistroHawkins;

/**
 *
 * @author zerep
 */
public class GeneradorEventos extends Thread{
    private AtomicBoolean hayTormenta;
    private AtomicBoolean hayApagon;
    private AtomicBoolean redMentalActiva;
    
    private Hawkins hawkins;
    private UpsideDown upsideDown;
    private RegistroHawkins registro;
    
    public GeneradorEventos(Hawkins hawkins, UpsideDown upsideDown, RegistroHawkins registro){
        this.hayTormenta = new AtomicBoolean(false);
        this.hayApagon = new AtomicBoolean(false);
        this.redMentalActiva = new AtomicBoolean(false);
        
        this.hawkins = hawkins;
        this.upsideDown = upsideDown;
        this.registro = registro; 
    }
    
    @Override
    public void run(){
        while(true){
            try{
            int eventoSeleccionado = (int) (Math.random()*4);
            Thread.sleep(30000 + (int)(Math.random()*30001));
            switch(eventoSeleccionado){
                case 0: // Caso del apagon del laboratorio
                    registro.escribirFichero("Ocurre un Apagon en el Laboratorio");
                    apagonLaboratorio();                  
                    System.out.println("=== SE APAGA EL LABORATORIO ===");
                    break;
                case 1:// Caso de la tormenta del UpsideDown
                    registro.escribirFichero("Ocurre una Tormenta en el Upside Down");
                    tormentaUpsideDown();
                    System.out.println("=== HAY UNA TORMENTA EN EL UPSIDE DOWN ===");
                    break;
                case 2:// Caso de la intervención de Eleven
                    registro.escribirFichero("Ocurre la Intervencion de Eleven");
                    intervencionEleven();
                    System.out.println("=== ELEVEN INTERVIENE ===");
                    break;
                case 3://Caso de la Activación de la Red Mental
                    registro.escribirFichero("Ocurre la activacion de la Red Mental");
                    redMentalActiva();                    
                    System.out.println("=== EL MINDFLYER HA ACTIVADO LA RED MENTAL ===");
                    break;
            }            
            Thread.sleep(5000 + (int)(Math.random()*5001));
            }catch(InterruptedException e){
                Thread.currentThread().interrupt();
                registro.escribirFichero("Ha ocurrido un error en la ejecución del Generador de Eventos");
            }
        }
    }
    
    public void apagonLaboratorio(){
        hayApagon.getAndSet(true);
    }
    
    public void tormentaUpsideDown(){
        hayTormenta.getAndSet(true);
    }
    
    public void intervencionEleven(){
        for(int i = 0; i < hawkins.getSangreRecolectada(); i++){
            Colmena.salirZona(Nino i);
        }
    } 
    
    public void redMentalActiva(){}
    
    public void reestablecerSistema(){}
}
