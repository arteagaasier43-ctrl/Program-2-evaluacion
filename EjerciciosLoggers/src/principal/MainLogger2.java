package principal;

import java.io.IOException;
import java.lang.System.Logger;
import java.lang.System.Logger.Level;


public class MainLogger2 {
	
    public static void main(String[] args) {
    		//Todo esto es para configurar los loggers
    	Logger logger = Logger.getLogger(MainLogger2.class.getName());		
		logger.setUseParentHandlers(true);
    	
    	
    	FileHandler fileHandler=null;
    	try {
    		fileHandler=new FileHandler("logs/calculadora.log",true);
    		fileHandler.setLevel(Level.ALL);
    		fileHandler.setFormatter(new SimpleFormatter());
    		logger.addHandler(fileHandler);
    	}catch(IOException e) {
    		System.err.println("No se pudo crear el fichero de log: "+e.getMessage());
    		return;
    	}
    		logger.setLevel(Level.ALL);
    		
    		
    		logger.info("Iniciando programa");
              	Calculator calc = new Calculator();
              	logger.info("Resultado de 3 + 4");
               	double r1 = calc.add(3, 4);
               	logger.info("Resultado de suma "+r1);
               	
              	
              	logger.info("Resultado de multiplicar 5*2 ");
              	double r2 = calc.mul(5, 2);
              	logger.info("Resultado resta "+r2);
              try {
                calc.div(10, 0);
              }catch(Exception e) {
            	  logger.severe("Error de division "+ e.getMessage());  
              }
              logger.info("Programa finalizado");
           }
}
