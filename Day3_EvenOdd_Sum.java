package Assignment;
import java.util.Scanner;
public class Day3_EvenOdd_Sum 
{
	public static void main(String[] args) 
	{
		Scanner sbj=new Scanner(System.in);
		System.out.println("Enter number"); 
		int num=sbj.nextInt();
		int osum=0;
		while(num>0)
		{
			int dig=num%10;
			if(dig%2!=0)
			{
				osum+=dig;
			}
			num/=10;
		}
		System.out.println("Odd sum: "+osum);
	} 
}
