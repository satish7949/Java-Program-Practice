package Assignment;
import java.util.Scanner;
// strong number is sum of factorial of each digit should be equal to  original number is calles strong number
// 145--------->factorial==>  1+24+120=145
public class Day5_StrongNumber 
{
	
	static int strong(int num)
	{
		int sum=0;
		while(num>0)
		{
			int dig=num%10;
			int fact=1;
			for(int r=2;r<=dig;r++)
			{
				fact*=r;
			}
			sum+=fact;
			num/=10;
		}
		return sum;
	}
	public static void main(String[] args) 
	{
		Scanner sobj=new Scanner(System.in);
		System.out.println("Enter number");
		int num=sobj.nextInt();
		int temp=num;
		int sum=strong(num);
		if(sum==temp)
		{
			System.out.println(temp+" is a strong number");
		}
		else
		{
			System.out.println(temp+" not a strong number");
		}
		
	}
}
