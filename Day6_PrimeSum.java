package Assignment;
import java.util.Scanner;
public class Day6_PrimeSum 
{
	static int sumOfPrimeNo(int x, int y) 
	{
		int sum=0;
		for(int r=x;r<=y;r++)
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
				sum+=r;
			}
		}
		return sum;
	}
	public static void main(String[] args) 
	{
		Scanner sbj=new Scanner(System.in);
		System.out.println("Enter first Number");
		int a=sbj.nextInt();
		System.out.println("Enter second Number ");
		int b=sbj.nextInt();
		int summ=sumOfPrimeNo(a,b);
		System.out.println(summ+" is sum of  all prime number between "+a+" to "+b);
		
	}
}
