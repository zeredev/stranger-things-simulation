    /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entidades;

import Eventos.GeneradorEventos;
import Localizaciones.*;
import Mundos.*;
import Recursos.RegistroHawkins;

/**
 *
 * @author zerep
 */
public class Demogorgon extends Thread{
    // --- ATRIBUTOS ---
    private String idDemogorgon;
    private Zona zonaActual;
    
    // Referencias al entorno
    private UpsideDown upsideDown;
    private Colmena colmena;
    private RegistroHawkins registro;

    // --- CONSTRUCTOR ---
    public Demogorgon(String idFormateado, RegistroHawkins registro, UpsideDown upsideDown, Colmena colmena) {
        // En tu clase Colmena ya generabas el String.format("D%04d"), así que lo recibimos directo
        this.idDemogorgon = idFormateado;
        this.registro = registro;
        this.upsideDown = upsideDown;
        this.colmena = colmena;
        
        // Todo Demogorgon nace y sale desde la Colmena
        this.zonaActual = colmena; 
    }

    public String getIdDemogorgon() {
        return idDemogorgon;
    }

    // --- EL CEREBRO DEL MONSTRUO (CICLO DE VIDA) ---
    @Override
    public void run() {
        // Pequeño retardo al nacer para no saturar los primeros milisegundos
        try { Thread.sleep((int)(Math.random() * 500) + 100); } catch (InterruptedException e) {}
        
        while (true) {
            try {
                // ==========================================
                // 1. EVENTO: INTERVENCIÓN DE ELEVEN
                // ==========================================
                // Si Eleven está actuando, el monstruo queda totalmente paralizado.
                while (GeneradorEventos.isIntervencionEleven()) {
                    Thread.sleep(200); 
                }

                // ==========================================
                // 2. FASE DE MOVIMIENTO (EVENTOS: APAGÓN Y RED MENTAL)
                // ==========================================
                // Solo patrulla o cambia de zona si hay luz en el laboratorio
                if (!GeneradorEventos.isHayApagon()) {
                    
                    // Abandona físicamente la zona en la que estaba
                    zonaActual.salirZona(this);
                    
                    // ¿A dónde va? Depende del Mind Flayer
                    if (GeneradorEventos.isRedMentalActiva()) {
                        Zona zonaMasPoblada = upsideDown.zonaConMasNinos();
                        
                        // CUIDADO SENIOR: Si no hay nadie en el mapa, zonaConMasNinos() 
                        // podría devolver null. Si es así, camina al azar.
                        if (zonaMasPoblada != null) {
                            zonaActual = zonaMasPoblada;
                        } else {
                            zonaActual = upsideDown.getZonaAleatoria();
                        }
                    } else {
                        // Comportamiento estándar
                        zonaActual = upsideDown.getZonaAleatoria();
                    }
                    
                    // Entra en su nuevo territorio de caza
                    zonaActual.entrarZona(this);
                }

                // ==========================================
                // 3. FASE DE CAZA Y COMBATE
                // ==========================================
                // Intenta atrapar a alguien de la zona actual (incluso si hay apagón, caza donde se quedó atrapado)
                Nino presa = zonaActual.cazarPresa();
                
                if (presa != null && !presa.isCapturado()) {
                    
                    // Calcula su letalidad en base a la Red Mental
                    int probabilidadAtrapar = GeneradorEventos.isRedMentalActiva() ? 80 : 30;
                    
                    // Tira el dado de 1 a 100
                    int tirada = (int) (Math.random() * 100) + 1;
                    
                    if (tirada <= probabilidadAtrapar) {
                        // ¡GOLPE CRÍTICO! El monstruo marca al niño. 
                        // El hilo del niño se dará cuenta en su propio while y se irá a la Colmena.
                        presa.setCapturado(true);
                        registro.escribirFichero("¡ALERTA! " + idDemogorgon + " ha despedazado las defensas y capturado a " + presa.getIdNino() + " en " + zonaActual.getNombreZona());
                        
                    } else {
                        // El ataque falló, el niño escapó esta vez
                        // (Opcional: registrar los fallos para ver la estadística del dado)
                        // registro.escribirFichero(presa.getIdNino() + " esquivó un ataque de " + idDemogorgon);
                    }
                }

                // ==========================================
                // 4. FASE DE DESCANSO (EVENTO: TORMENTA)
                // ==========================================
                // El Demogorgon descansa antes de dar la siguiente vuelta.
                // Si hay tormenta, se vuelve frenético y el descanso se reduce a la mitad.
                int tiempoDescanso = GeneradorEventos.isHayTormenta() ? 500 : 1000;
                Thread.sleep(tiempoDescanso);

            } catch (InterruptedException e) {
                // Si el hilo principal decide apagar el simulador (interrupt)
                System.out.println(idDemogorgon + " se ha desintegrado en cenizas.");
                break; 
            }
        }
    }
}
