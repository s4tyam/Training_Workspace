package sample;

public non-sealed class Rectangle extends Shape{
	Rectangle(double length, double breadth) {
		this.length = length;
		this.breadth = breadth;
	} 
	
	public void findArea() {
		System.out.println("Area Of Reactangle is " + (length * breadth));
	}
}
