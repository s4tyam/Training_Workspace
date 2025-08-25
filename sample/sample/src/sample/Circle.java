package sample;

public non-sealed class Circle extends Shape{
	Circle(double radius) {
		this.radius = radius;
	}
	
	public void findArea() {
		System.out.println("Area of Circle is: " + (Math.PI * radius * radius));
	}
}
