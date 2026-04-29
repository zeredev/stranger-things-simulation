/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entidades;


import Eventos.GeneradorEventos;
import Mundos.*;
import Recursos.*;
import Localizaciones.*;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 *
 * @author zerep
 */
public class Nino extends Thread{
    private String idNino;
    private AtomicBoolean capturado;
    private int sangreRecolectada;
    
    private Hawkins hawkins;
    private Sotano sotano;
    private UpsideDown upsideDown;
    private Colmena colmena;
    
    private RegistroHawkins registroHawkins;
    
    public Nino(int idNumerico, Hawkins hawkins, UpsideDown upsideDown, RegistroHawkins registroHawkins) {
        // Formateo estricto a 4 dígitos rellenando con ceros (ej. 1 -> "N0001")
        this.idNino = String.format("N%04d", idNumerico);
        this.capturado = new AtomicBoolean(false);
        this.sangreRecolectada = 0;
        this.registroHawkins = registroHawkins;
        this.upsideDown = upsideDown;
        this.hawkins = hawkins;
        
        this.sotano = hawkins.getSotanoByers();
        this.colmena = upsideDown.getColmena();
 
    }

    // --- GETTERS Y SETTERS ---
    public String getIdNino() { 
        return idNino; 
    }
    
    public boolean isCapturado() { 
        return capturado.get(); 
    }
    
    // Este es el método que llamará el Demogorgon cuando gane la pelea
    public void setCapturado(boolean estado) { 
        this.capturado.set(estado); 
    }

    // --- CICLO DE VIDA (EL MOTOR DEL HILO) ---
    @Override
    public void run() {
        while (true) {
            try {
                // 1. DESCANSO INICIAL
                // Duermen un tiempo aleatorio en Hawkins para que no vayan todos en tromba al portal
                Thread.sleep((int) (Math.random() * 3000) + 1000);
                
                // 2. IR AL SÓTANO Y ELEGIR PORTAL
                sotano.entrarZona(this);
                Portal portalElegido = sotano.getPortalAleatorio();
                
                // 3. CRUZAR (Aquí tu CyclicBarrier los detendrá hasta que haya grupo)
                portalElegido.pasarAlUpsideDown(this);
                sotano.salirZona(this); // Abandona físicamente el sótano
                
                // 4. MOVERSE POR EL UPSIDE DOWN
                Zona zonaDestino = upsideDown.getZonaAleatoria();
                zonaDestino.entrarZona(this);
                registroHawkins.escribirFichero(idNino + " empieza a buscar sangre en: " + zonaDestino.getNombreZona());
                
                // 5. BUCLE DE RECOLECCIÓN (El "Combate Pasivo")
                // Se queda aquí hasta conseguir 5 unidades de sangre o hasta que un Demogorgon lo marque
                while (sangreRecolectada < 5 && !capturado.get()) {
                    int tiempoRecoleccion = GeneradorEventos.isHayTormenta() ? 1000 : 500;
                    Thread.sleep(tiempoRecoleccion);
    
                    if (!isCapturado()) {
                    sangreRecolectada++;
                    }
                }
                
                // 6. FIN DE LA EXCURSIÓN: HORA DE COMPROBAR EL DESTINO
                zonaDestino.salirZona(this); // Sale de la zona de recolección
                
                if (capturado.get()) {
                    // --- PERDIÓ LA PELEA ---
                    // Va directo a la prisión. ¡Ojo! Aquí dentro es donde tu código hace el wait()
                    colmena.meterPresa(this); 
                    
                    // --- SI EL HILO PASA ESTA LÍNEA, ES QUE ELEVEN LE HA HECHO UN NOTIFY() ---
                    this.sangreRecolectada = 0; // El monstruo le robó todo
                    this.capturado.set(false);  // Vuelve a estar sano y libre
                    
                    // Huye a toda velocidad hacia Hawkins con prioridad máxima
                    registroHawkins.escribirFichero(idNino + " ha sido rescatado y huye hacia el portal.");
                    
                    // --- AQUÍ ESTÁ EL CAMBIO ---
                    if (GeneradorEventos.isIntervencionEleven()) {
                        // Si la que le ha despertado es Eleven, vuelve a la Calle Principal
                        portalElegido.volverAHawkins(this, colmena, hawkins.getCallePrincipal());
                    } else {
                        // Por si acaso en el futuro hay otra forma de escapar, vuelve al sótano por defecto
                        portalElegido.volverAHawkins(this, colmena, sotano);
                    }                   
                } else {
                    // --- GANÓ / SOBREVIVIÓ ---
                    registroHawkins.escribirFichero(idNino + " consiguió " + sangreRecolectada + " unidades y vuelve a casa.");
                    // 1. REGRESO Y DEPÓSITO
                    // El portal lo deja en la Radio WSQK
                    portalElegido.volverAHawkins(this, zonaDestino, hawkins.getRadioWSQK());

                    // Al llegar, deposita la sangre automáticamente
                    hawkins.depositarSangre(this.sangreRecolectada);
                    this.sangreRecolectada = 0; // Vacía sus bolsillos

                    // 2. ACTIVIDAD EN LA RADIO WSQK
                    // (Ya entró en la zona a través del portal, así que solo esperamos)
                    registroHawkins.escribirFichero(idNino + " descansa en la Radio WSQK.");
                    try {
                        // Tiempo aleatorio entre 2 y 4 segundos (2000ms + hasta 2000ms extra)
                        Thread.sleep(2000 + (int)(Math.random() * 2001));
                    } catch (InterruptedException e) { /* Manejar interrupción */ }

                    // Sale de la Radio para ir a la calle
                    hawkins.getRadioWSQK().salirZona(this);

                    // 3. ACTIVIDAD EN LA CALLE PRINCIPAL
                    hawkins.getCallePrincipal().entrarZona(this);
                    registroHawkins.escribirFichero(idNino + " deambula por la Calle Principal.");
                    try {
                        // Tiempo aleatorio entre 3 y 5 segundos (3000ms + hasta 2000ms extra)
                        Thread.sleep(3000 + (int)(Math.random() * 2001));
                    } catch (InterruptedException e) { /* Manejar interrupción */ }

                    // Termina de deambular y sale de la calle
                    hawkins.getCallePrincipal().salirZona(this);

                    // 4. REGRESO AL SÓTANO (El bucle while(true) volverá al inicio y entrará en el Sótano)
                    registroHawkins.escribirFichero(idNino + " regresa al Sótano Byers para planear el siguiente viaje.");
                }
            } catch (InterruptedException e) {
                System.out.println(idNino + " fue interrumpido y termina su partida.");
                break; // Rompe el bucle si el hilo principal manda parar todo el juego
            }
        }
    }
}

