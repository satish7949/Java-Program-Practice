package Assignment;
import java.util.Scanner;
public class MultiplyOfAllDigit
{
	public static void main(String[] args) 
	{
		Scanner sbj=new Scanner(System.in);
		System.out.println("Enter number");
		int num=sbj.nextInt();
		long product=1;
		for(int r=num;num>0;num/=10)
		{
			int digit=num%10;
			product *= digit;
		}
		System.out.println("Product of All digit: "+product);
	}
}
