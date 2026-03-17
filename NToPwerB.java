package Assignment;
import java.util.Scanner;
public class NToPwerB 
{
	public static void main(String[] args) 
	{
		Scanner sobj=new Scanner(System.in);
		System.out.println("Enter n value");
		int n=sobj.nextInt();
		System.out.println("Enter power value ");
		int b=sobj.nextInt();
		int power=1;
	//==============================first for loop=================
		for(int r=1;r<=b;r++)
		{
			power*=n;
			
		}
		
	//=======================second while loop=====================	
	//	while(b>0)
	//	{
	//		power*=n;
	//		b--;
	//	}
		System.out.println(power);
	}
}
