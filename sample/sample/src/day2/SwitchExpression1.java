package day2;

public class SwitchExpression1 {

	public static void main(String[] args) {
		int category = 2;
		
		switch(category) {
		case 1 -> System.out.println("40%");
		case 2 -> System.out.println("50%");
		case 3 -> System.out.println("15%");
		default -> System.out.println("10%");
		}
		
		String week = "mon";
		String message = switch(week) {
		case "mon" -> {yield "Working Day";}
		case "wed" -> {yield "Working Days";}
		case "friday" -> {yield "Last working Day of week";}
 		default -> throw new RuntimeException("Invalid Input of the week");
		};
		
		System.out.println(message);

	}

}
