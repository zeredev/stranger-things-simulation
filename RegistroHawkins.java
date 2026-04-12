
package Recursos;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 *
 * @author zerep
 */
public class RegistroHawkins {
    private PrintWriter escritor;
    private DateTimeFormatter fechaFormato;
    
    public RegistroHawkins(){
        try{
            FileWriter fw = new FileWriter("hawkins.txt", true);
            this.escritor = new PrintWriter(fw, true);
            
            this.fechaFormato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"); 
            
        }catch(IOException e){
            System.out.println("Ha ocurrido un error al crear el archivo log."); 
        } 
    }

    public synchronized void escribirFichero(String mensaje){
        if(escritor != null){
            String tiempoSuceso = LocalDateTime.now().format(fechaFormato);
            String mensajeFinal = "[" + tiempoSuceso + "] " + mensaje; 
            
            escritor.println(mensajeFinal);
            System.out.println(mensajeFinal); 
        }
    }
    
    public void terminarRegistro(){
        if(escritor != null){
            escritor.close();
        }   
    }
}
  