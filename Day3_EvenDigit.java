package Assignment;
import java.util.Scanner;
public class Day3_EvenDigit 
{
	public static void main(String[] args) 
	{
	 Scanner sbj=new Scanner(System.in);
	 System.out.println("Enter number");
	 int num=sbj.nextInt();
	 int ecount=0;
	 while(num>0)
	 {
		 int dig=num%10;
		 if(dig%2==0)
		 {
			 ecount++;
		 }
		 num/=10;
	 }
	 System.out.println("No of even digit present are: "+ecount);
	}
}
