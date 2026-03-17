package Assignment;

import java.util.Scanner;

public class Day9_SwapingWithTemp {
public static void main(String[] args) {
	Scanner sobj=new Scanner(System.in);
	System.out.println("Enter first number");
	int a=sobj.nextInt();
	System.out.println("Enter second number");
	int b=sobj.nextInt();
	
	System.out.println("---------Before swapping--------------");
	System.out.println("A= "+a);
	System.out.println("B= "+b);
	
	int temp=0;
	temp=a;
	a=b;
	b=temp;
	System.out.println("---------After swapping--------------");
	System.out.println("A= "+a);
	System.out.println("B= "+b);
	 
}
}
