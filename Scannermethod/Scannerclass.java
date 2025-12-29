package Scannermethod;

import java.util.Scanner;

public class Scannerclass {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the name: ");
		String name2=sc.nextLine();
		System.out.println(name2);
		
		System.out.println(" ");
	    System.out.println("Enter the numbers:");
		int a=sc.nextInt();
		int b=sc.nextInt();
		int c=a*b;
		
		System.out.println(c);
		
		System.out.println(" ");
		System.out.println("Enter the name: ");
		
		String name=sc.next();
		
		System.out.println(name); 
		
		System.out.println(" ");
        System.out.println("Index method:");
		char cc=sc.next().charAt(1);
		System.out.println(cc);
         
		System.out.println(" ");
		System.out.println("Enter the double value:");
        double d=sc.nextDouble();
        System.out.println(d);
        
        System.out.println(" ");
        System.out.println("Enter the float number:");
        float f=sc.nextFloat();
        System.out.println(f);
        
        System.out.println(" ");
        System.out.println("Enter true or false");
        boolean bb=sc.nextBoolean();
        System.out.println("You Enter : "+bb);
        
        System.out.println(" ");
        System.out.println("Enter the long integer");
        long l=sc.nextLong();
        System.out.println(l);
        
        System.out.println(" ");
        System.out.println("Enter short integer");
        short s=sc.nextShort();
        System.out.println(s);
        
        System.out.println(" ");
        System.out.println("Enetr Byte value:");
        byte by=sc.nextByte();
        System.out.println("You Enter:"+by);
        
       
        
	}

}
