package pe.edu.upeu.syspoo;

import java.awt.EventQueue;
import org.springframework.boot.WebApplicationType;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;
import pe.edu.upeu.syspoo.gui.MainGUIR;

@SpringBootApplication
public class SysPooSwingApplication {
    
    
	public static void main(String[] args) {    
            SpringApplicationBuilder builder = new SpringApplicationBuilder(SysPooSwingApplication.class);
            builder.headless(false);
            builder.web(WebApplicationType.NONE); 
            ConfigurableApplicationContext context = builder.run(args);
            
            EventQueue.invokeLater(() -> {
                MainGUIR mainFrame = context.getBean(MainGUIR.class);
                mainFrame.setVisible(true);
            });
            
	}

}
