package base;

import java.io.IOException;
import java.util.logging.*;

public class MainLogger1 {
	
    public static void main(String[] args) {
    		//Todo esto es para configurar los loggers
    	//  1 Crear el logger
    		Logger logger = Logger.getLogger(MainLogger1.class.getName());		
    		logger.setUseParentHandlers(false);
    		
    		FileHandler fileHandler =null;
    	
    		//Hasta aqui
    		
    		try {
    			fileHandler = new FileHandler("logs/calculadora.log",true);
    			fileHandler.setLevel(Level.ALL);
    			fileHandler.setFormatter(new SimpleFormatter());
    		}catch(IOException mensaje) {
    			System.err.println("No se pudo crear el fichero log: "+mensaje.getMessage());
    			return;
    		}
    		
    		logger.setLevel(Level.ALL);
    		
    		logger.info("Iniciando programa");
              	Calculator calc = new Calculator();
              	logger.info("Resultado de 3 + 4");
               	double r1 = calc.add(3, 4);
               	logger.info("Resultado de suma "+r1);
               	
              	
              	logger.info("Resultado de multiplicar 5*2");
              	double r2 = calc.mul(5, 2);
              	logger.info("Resultado resta"+r2);
              try {
                calc.div(10, 0);
              }catch(Exception e) {
            	  logger.severe("Error de division"+ e.getMessage());  
              }
              logger.info("Programa finalizado");
           }
}