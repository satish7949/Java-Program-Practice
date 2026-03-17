package Assignment;
import java.util.Scanner;
public class Day8_NearestPrimeNumber {
	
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
	System.out.println("Enter number");
	int n=sobj.nextInt();
	int prev=n-1,after=n+1;
	while(true)
	{
		boolean rs=isPrime(n);
		if(rs==true)
		{
			System.out.println("Nearest Prime no: "+n);
			break;
		}
		
		boolean rs1=isPrime(prev);
		if(rs1==true)
		{
			System.out.println("Nearest Prime no: "+prev);
			break;
		}
		
		boolean rs2=isPrime(after);
		if(rs2==true)
		{
			System.out.println("Nearest Prime no: "+after);
			break;
		}
		
		prev--;
		after++;
				
	}
	
}

}
