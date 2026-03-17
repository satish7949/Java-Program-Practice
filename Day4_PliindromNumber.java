package Assignment;
import java.util.Scanner;
public class Day4_PliindromNumber 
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
		if(rev==temp)
		{
			System.out.println(temp+" is a pallindrom number");
		}
		else 
		{
			System.out.println(temp+" not a pallindrom number");
		}
	}
}
