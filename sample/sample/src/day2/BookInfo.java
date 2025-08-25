package day2;

import java.util.HashMap;
import java.util.Map;

public class BookInfo {
	public static void main(String[] args) {
		HashMap<Integer, Book> map = new HashMap<>();
		
		map.put(1, new Book(1, "The Hobbit", "JRR", 500));
		map.put(2,  new Book(2, "Rich and poor dad", "Starling", 699));
		map.put(3,  new Book(3, "The Netwon", "Netwon", 599));
		
		
		for(Map.Entry<Integer, Book> entry: map.entrySet()) {
			System.out.println("Key: " + entry.getValue().id);
			System.out.println("Author: " + entry.getValue().author);
			System.out.println("Title: " + entry.getValue().title);
			System.out.println("Price: " + entry.getValue().price);
		}
	}
}
