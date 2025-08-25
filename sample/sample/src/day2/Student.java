
 package day2;

public record Student(int rollno, String stdname) {
	
	public int rollno() {
		return rollno;
	}

	public String stdname() {
		return stdname;
	}
	
	
}
