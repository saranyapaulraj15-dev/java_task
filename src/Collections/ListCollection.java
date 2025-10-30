package Collections;

import java.util.ArrayList;
import java.util.List;

public class ListCollection {

	public static void main(String[] args) {
		
		List<Object> x=new ArrayList<Object>();
		
		List<Integer> y=new ArrayList<Integer>();
		
		y.add(90);
		y.add(23);
		y.add(5);
		
		
		x.add("Apple");
		x.add("Orange");
		x.add("Grapes");
		x.add("Banana");
		x.add('s');
		x.add('T');
		x.add(5);
		x.add(18);
		
		//System.out.println(x);
		
		//System.out.println("Size os the list is : ");
		//System.out.println(x.size());
		
        //System.out.println(x.get(3));
        
        //x.add(4,"Papaya");
        //System.out.println(x);
        
        //x.addAll(y);
        //System.out.println(x);
        
        
       // x.remove(6); 
      //  System.out.println(x);
        
       // x.remove("Grapes");
       // System.out.println(x);
		
        
       // x.clear();
       //System.out.println(x);
        
      // x.set(1, y);
       //System.out.println(x);
       
       // System.out.println(x.isEmpty());
              
       //    System.out.println(x.indexOf("Grapes"));
        
      //  System.out.println(x.contains("pomagrande"));
		
       // System.out.println(x.lastIndexOf("Papaya"));
        
       // Object[] arr=x.toArray();
        //for( Object fruit:arr) {
        	// System.out.println(fruit); 
        //}
       
        
       // System.out.println(x.subList(2, 6));
        
       x.retainAll(y);
       System.out.println(x);
        
       x.removeAll(y);
       System.out.println(x);
        
	}

}
