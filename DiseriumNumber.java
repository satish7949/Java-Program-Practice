package Assignment;
import java.util.Scanner;
//t
public class DiseriumNumber 
{
	static int power(int rem, int cd)
	{
		int pow=1;
		for(int r=1;r<=cd;r++)
		{
			pow*=rem;
		}
		return pow;
	}
	
	static int countDigit(int n)
	{ 
		int count=0;
		while(n>0)
		{
			count++;
			n/=10;
		}
		return count;
	}
	
	static void diserumNumber(int n)
	{
		int cd=countDigit(n);
		System.out.println(cd);
		int sum=0;int temp=n;
		
		while(n>0)
		{
			int rem=n%10;
			int pow=power(rem,cd);
			sum+=pow;
			cd--;
			n/=10;
		}
		
		if(sum==temp)
		{
			System.out.println(temp+" Diserium Number");
		}
		else
		{
			System.out.println("Not a diserium Number");
		}
		
	}
	public static void main(String[] args) 
	{
		Scanner sobjr=new Scanner(System.in);
		System.out.println("Enter number");
		int n=sobjr.nextInt();
		diserumNumber(n);
	}
}
