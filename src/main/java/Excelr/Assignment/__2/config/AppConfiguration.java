package Excelr.Assignment.__2.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import Excelr.Assignment.__2.db.DBConnection;

@Configuration
public class AppConfiguration {
	
	
	@Bean
    public DBConnection databaseConnection() {
        return new DBConnection();
    }

}
