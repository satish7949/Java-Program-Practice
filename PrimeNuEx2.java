package Assignment;
import java.util.Scanner;
public class PrimeNuEx2 
{
	static boolean isPrime(int x)
	{
		if(x<=1)
		{
			return false;
		}
		for(int r=2;r<=x/2;r++)
		{
			if(x%r==0)
				return false;
		}
		return true;
	}
	public static void main(String[] args)
	{
		Scanner sbj=new Scanner(System.in);
		System.out.println("Eneter any number");
		int n=sbj.nextInt();
		boolean res=isPrime(n);
		if(res==true)
		{
			System.out.println(n+" is a prime number");
		}
		else
		{
			System.out.println(n+" not a prime number");
		}
	}
}
