package day2;

public sealed class Parent permits Son, Daughter{
	public int property;
	public String name;
	
	public Parent(int property, String name) {
		super();
		this.property = property;
		this.name = name;
	}
	
	
}
