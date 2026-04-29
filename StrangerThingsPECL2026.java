
package Main;

import Mundos.*;
import Recursos.*;
import Interfaz.*;
import Entidades.*;
import Eventos.*;
import java.util.ArrayList;

/**
 *
 * @author zerep
 */
public class StrangerThingsPECL2026 {

    public static void main(String[] args) {
        System.out.println("=== INICIANDO SIMULADOR STRANGER THINGS ===");

        // 1. PREPARACIÓN INICIAL
        RegistroHawkins registro = new RegistroHawkins();
        UpsideDown upsideDown = new UpsideDown(registro); // Lo necesitamos para las zonas de destino

        // 2. CREACIÓN DE LA LISTA DE PORTALES
        // Creamos la lista ANTES de crear el mundo de Hawkins
        ArrayList<Portal> listaPortales = new ArrayList<>();
        
        // Añadimos los portales usando las zonas que ya existen en el Upside Down
        listaPortales.add(new Portal("Portal Bosque", upsideDown.getBosque(), 2));
        listaPortales.add(new Portal("Portal Lab", upsideDown.getLaboratorio(), 3));
        listaPortales.add(new Portal("Portal Centro", upsideDown.getCentroComercial(), 4));
        listaPortales.add(new Portal("Portal Alcantarillado", upsideDown.getAlcantarillado(), 2));

        // 3. CREACIÓN DE HAWKINS
        // Le pasamos la lista de portales al constructor de Hawkins
        Hawkins hawkins = new Hawkins(registro, listaPortales);

        // 4. ARRANCAR EL GESTOR DE EVENTOS
        GeneradorEventos eventos = new GeneradorEventos(hawkins, upsideDown, registro);
        eventos.start();

        // 5. ARRANCAR DEMOGORGONS (En la Colmena)
        int numDemogorgons = 1;
        for (int i = 1; i <= numDemogorgons; i++) {
            String idDemo = String.format("D%04d", i);
            Demogorgon demo = new Demogorgon(idDemo, registro, upsideDown, upsideDown.getColmena());
            demo.start();
        }
        
        // 7. MOSTRAR LA INTERFAZ GRÁFICA
        java.awt.EventQueue.invokeLater(() -> {
            Interfaz pantalla = new Interfaz(hawkins, upsideDown);
            pantalla.setVisible(true);
        });

        // 6. ARRANCAR NIÑOS (Empiezan su aventura)
        int numNinos = 1500;
        for (int i = 1; i <= numNinos; i++) {
            // El constructor de Nino ya se encarga de guardarse Hawkins y UpsideDown
            Nino nino = new Nino(i, hawkins, upsideDown, registro);
            nino.start();            
            try{
                Thread.sleep(500 + (int)(Math.random()*1501));
            }catch(InterruptedException e){
                System.out.println("Ha habido un problema con la generación de niños");
            }
        }       
    }
}
    
