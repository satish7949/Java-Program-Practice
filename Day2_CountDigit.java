package Assignment;
import java.util.Scanner;
public class Day2_CountDigit 
{	
	public static void main(String[] args) 
	{
		Scanner sbj=new Scanner(System.in);
		System.out.println("Enter number");
		int num=sbj.nextInt();
		int count=0;
		for( int r=num;num>0;num/=10)
		{
			int digit=num%10;
			count++;
		}
		System.out.println(count);
	}
}
