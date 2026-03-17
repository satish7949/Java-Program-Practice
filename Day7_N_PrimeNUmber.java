//WAP to find n prime number

package Assignment;
import java.util.Scanner;
public class Day7_N_PrimeNUmber {

	static boolean isPrime(int temp)
	{
		if(temp<=1)
			return false;
		for(int r=2;r<=temp/2;r++)
		{
			if(temp%r==0)
				return false;
		}
		return true;
	}
	
	public static void main(String[] args) {
		Scanner sobj=new Scanner(System.in);
		System.out.println("Enter n prime numbers");
		int n=sobj.nextInt();
		int temp=1;
		int count=0;
		while(temp>0)
		{
			boolean pr=isPrime(temp);
			if(pr==true)
			{
				System.out.print(temp+" ");
				count++;
			}
			if(count==n)
				break;
			temp++;
		}
	}
}
