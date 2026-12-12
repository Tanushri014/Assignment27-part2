package Excelr.Assignment.__2.model;

public class School {

	 private Student student;

	    public School(Student student) {
	        this.student = student;
	    }

	    public void display() {
	        System.out.println("School has student: " + student);
	    }
}
