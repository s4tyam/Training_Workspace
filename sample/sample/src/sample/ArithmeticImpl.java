package sample;

public class ArithmeticImpl {
	public static void main(String[] args) {
		Arithmetic ath = () -> {
			System.out.println("My name");			
		};
		ath.add();
		ath.display();
		Arithmetic.message();
	}
}
