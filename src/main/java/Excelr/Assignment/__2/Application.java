package Excelr.Assignment.__2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import Excelr.Assignment.__2.config.AppConfiguration;
import Excelr.Assignment.__2.db.DBConnection;
import Excelr.Assignment.__2.model.School;


public class Application {

	public static void main(String[] args) {
		AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfiguration.class);

        DBConnection db = context.getBean(DBConnection.class);
        db.executeQuery();

        context.close(); 
	
	}

}
