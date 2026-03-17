package Assignment;
import java.util.Scanner;
public class Day5_StrongNumberEx2 
{
	static void isStrongNumber(int n) 
	{
		int temp=n;
		int sum=0;
		while(n>0)
		{
			int rem=n%10;
			int fact=factorial(rem);
			sum +=fact;
			n/=10;
		}
		if(temp==sum)
		{
			System.out.println("Strong number");
		}
		else
		{
			System.out.println("Not a Strong ");
		}		
	}
	
	static int factorial(int rem) 
	{
		int fact=1;
		for(int r=rem;r>=1;r--)
		{
			fact*=r;
		}
		return fact;
	}

	public static void main(String[] args) 
	{
	 Scanner sbj=new Scanner(System.in);
	 System.out.println("Enter number"); 
	 int n=sbj.nextInt();
	 isStrongNumber(n);
	}
}
