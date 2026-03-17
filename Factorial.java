package Assignment;
import java.util.Scanner;

public class Factorial 
{
	public static void main(String[] args) 
	{
		Scanner sbj=new Scanner(System.in);
		System.out.println("Enter value");
		int n=sbj.nextInt();
		long fact=1;
		for(int r=2;r<=n;r++)
		{
			fact*=r;
		}
		System.out.println(fact+" is a factorial of "+n);
	}
}
