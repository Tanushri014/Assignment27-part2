package Excelr.Assignment.__2.db;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

public class DBConnection {
	
	//constructor
	//post
	//query
	//pre
	 public DBConnection() {
	        System.out.println("1. Constructor: DatabaseConnection object created");
	    }

	    @PostConstruct
	    public void openConnection() {
	        System.out.println("2. @PostConstruct: Opening database connection...");
	    }

	    public void executeQuery() {
	        System.out.println("3. Bean in use: Executing query on the database");
	    }

	    @PreDestroy
	    public void closeConnection() {
	        System.out.println("4. @PreDestroy: Closing database connection...");
	        		}
}
