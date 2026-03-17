package Assignment;
import java.util.Scanner;
public class NearestPrimeNumber {
	
	static boolean isPrime(int n)
	{
		if(n<=1)
			return false;
		for(int r=2;r<=n/2;r++)
		{
			if(n%r==0)
			{
				return false;
			}
		}
		return true;
	}
	
	
public static void main(String[] args) {
	Scanner sobj=new Scanner(System.in);
	System.out.println("Enter number to check nearest prime");
	int n=sobj.nextInt();
	int prv=n-1,nx=n+1;
	while(true)
	{
		boolean rs=isPrime(n);
		if(rs==true)
		{
			System.out.println(n);
			break;
		}
		
		
		boolean rs1=isPrime(prv);
		if(rs1==true)
		{
			System.out.println(prv);
			break;
		}
		
		boolean rs2=isPrime(nx);
		if(rs2==true)
		{
			System.out.println(nx);
			break;
		}
		prv--;
		nx++;
		
	}
	
}
}
