package sample;

import java.util.ArrayList;
import java.util.Iterator;

public class ArrayListExample {
	public static void main(String[] args) {
		
		ArrayList list = new ArrayList();
		list.add(456);
		list.add("sutherland");
		list.add(null);
		list.add('k');
		list.add(456);
		
		System.out.println(list + " " + list.size());
		list.add(1, "Hyderabad");
		System.out.println(list + " " + list.size());
		list.remove("sutherland");
		System.out.println(list + " " + list.size());
		list.remove(Integer.valueOf(456));
		System.out.println(list + " " + list.size());
		
		Iterator itr = list.listIterator();
		while(itr.hasNext()) {
			Object obj = itr.next();
			if(obj instanceof Integer) {
				System.out.println(obj);
			}
		}
		
	}

}
