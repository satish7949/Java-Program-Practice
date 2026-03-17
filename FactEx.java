package Assignment;
import java.util.Scanner;
public class FactEx 
{
	public static void factor(int num)
	{
		int count=0;
		for(int r=1;r<=num;r++)
		{
			if(num%r==0)
			{
				count++;
//				System.out.print(r+" ");
			}
		}
		System.out.println("\nFactor: "+count);
	}
	public static void main(String[] args) 
	{
		Scanner sbj=new Scanner(System.in);
		System.out.println("Enter number");
		int num=sbj.nextInt();
		factor(num);
	}
}
