package Assignment;
import java.util.Scanner;
//Armstrong Number-----Sum of power of each digit is called armstrong number
//example----153----digit=3---1power3 + 5power3 + 3power3 == 153 (153 is armstrong number)
public class ArmStrongNumber 
{	
	static int power(int n, int count)
	{
	int sum=0;
		while(n>0)
		{  int pow=1;
			int dig=n%10;
			for(int r=1;r<=count;r++)
			{
				pow*=dig;
			}
			sum+=pow;
			n/=10;
		}
		return sum;
	}
	
	static int countDigit(int n)
	{
		int count=0;
		while(n>0)
		{
			int dig=n%10;
			count++;
			n/=10;
		}
		return count;
	}
	
	static void armStrongNumber(int n)
	{
		int temp=n;
		int count=countDigit(n);
		System.out.println(count);
		
		int sum=power(n,count);
		System.out.println(sum);
		
		if(sum==temp)
		{
			System.out.println("ArmStrong number");
		}
		else
		{
			System.out.println("Not a armstrong number");
		}
		
	}
	
	public static void main(String[] args) 
	{
		Scanner sobj=new Scanner(System.in);
		System.out.println("Enter number");
		int num=sobj.nextInt();
		armStrongNumber(num);
		
	}
}
