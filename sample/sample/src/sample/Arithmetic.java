package sample;

public interface Arithmetic {
	void add();
	
	default void display() {
		System.out.println("this is the default method");
	}
	
	static void message() {
		System.out.println("This is the static method");
	}
}
