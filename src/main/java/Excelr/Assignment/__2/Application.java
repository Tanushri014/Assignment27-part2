package Excelr.Assignment.__2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import Excelr.Assignment.__2.model.School;


public class Application {

	public static void main(String[] args) {
		ApplicationContext context=new ClassPathXmlApplicationContext("applicationContext.xml");
	
		School school = context.getBean("school", School.class);
        school.display();
	
	}

}
