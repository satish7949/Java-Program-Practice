// WAP to find nth prime number
package Assignment;
import java.util.Scanner;
public class Day7_Nth_PrimeNumber {
	
	static boolean isPrime(int temp)
	{
		if(temp<=1)
			return false;
		for(int r=2;r<=temp/2;r++)
		{
			if(temp%r==0)
			{
				return false;
			}
		}
		return true;
	}
	
public static void main(String[] args) {
	Scanner sobj=new Scanner(System.in);
	System.out.println("Enter nth number to check prime ");
	int n=sobj.nextInt();
	int temp=1,count=0;
	while(temp>0)
	{
		boolean res = isPrime(temp);
		if(res==true)
		{
			count++;
		}
		if(count==n)
		{
			System.out.println(temp);
			break;
		}
		temp++;	
	}
}
}
