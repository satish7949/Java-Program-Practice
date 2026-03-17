package Assignment;
import java.util.Scanner;

public class Day9_SwappinWithoutTemp {
	public static void main(String[] args) {
		Scanner sobj=new Scanner(System.in);
		System.out.println("Enter first number");
		int a=sobj.nextInt();
		System.out.println("Enter second number");
		int b=sobj.nextInt();
		
		System.out.println("---------Before swapping--------------");
		System.out.println("A= "+a);
		System.out.println("B= "+b);
		
		a=a+b;
		b=a-b;
		a=a-b;
		
		System.out.println("---------After swapping--------------");
		System.out.println("A= "+a);
		System.out.println("B= "+b);
		 
	}
}
