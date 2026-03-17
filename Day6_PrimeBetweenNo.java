package Assignment;
import java.util.Scanner;
public class Day6_PrimeBetweenNo 
{
	static void primeNumbers(int a,int b)
	{
		for(int r=a;r<=b;r++)
		{
			int count=0;
			for(int c=1;c<=r;c++)
			{
				if(r%c==0)
				{
					count++;
				}
			}
			if(count==2)
			{
				System.out.print(r+" ");
			}
		}
	}
	
	public static void main(String[] args) 
	{
	 Scanner sbj=new Scanner(System.in);
	 System.out.println("Enter first number");
	 int n=sbj.nextInt();
	 System.out.println("Enter second number");
	 int m=sbj.nextInt();
	 primeNumbers(n,m);
	}
}
