package Assignment;
import java.util.Scanner;
public class Day4_NeonNumber 
{
	public static void main(String[] args)
	{
//		NEON number-->if the given number's of sqr and their the sum equals to the original number is called neon number
//		ex--9^2=81----->8+1=9 neon number
		Scanner sbj=new Scanner(System.in);
		System.out.println("Enter number");
		int num=sbj.nextInt();
		int sqr=num*num;
		int sum=0;
		while(sqr>0)
		{
			int dig=sqr%10;
			sum+=dig;
			sqr/=10;
		}
		if(num==sum)
		{
			System.out.println(num+" is a neon number");
		}
		else
		{
			System.out.println(num+" not a neon number");
		}
	}
}
