package Assignment;
import java.util.Scanner;
public class Day5_PrimeNumber
{
	static boolean Prime(int num)
	{
		int count=0;
		for(int r=1;r<=num;r++)
		{
			if(num%r==0)
			{
				count++;
			}
		}
		if(count==2)
			return true;
		else
			return false;

	}
	public static void main(String[] args) 
	{
	Scanner sobj=new Scanner(System.in);
	System.out.println("Enter number ");
	int num=sobj.nextInt();
	if(Prime(num)==true)
	{
		System.out.println(num+" is a prime number");
	}
	else
	{
		System.out.println(num+" Not a prime number");
	}
	
	}
}
