package Assignment;
import java.util.Scanner;
public class Day3_Reverse_Digit 
{
	public static void main(String[] args) 
	{
		Scanner sbj=new Scanner(System.in);
		System.out.println("Enter number");
		int num=sbj.nextInt();
		int rev=0,temp=num;
		while(num>0)
		{
			int dig=num%10;
			rev=dig+rev*10;
			num/=10;
		}
		System.out.println("Original digit is: "+temp);
		System.out.println("Reverse digit is: "+rev);
	}
}
