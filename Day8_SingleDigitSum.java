package Assignment;
import java.util.Scanner;

public class Day8_SingleDigitSum {
	
	static int sumOfDigit(int n)
	{
		int sum=0;
		while(n>0)
		{
			int rem=n%10;
			sum+=rem;
			n/=10;
		}
		return sum;
	}
	
public static void main(String[] args) {
	Scanner sobj=new Scanner(System.in);
	System.out.println("Enter number");
	int n=sobj.nextInt();
	while(n>0)
	{
		int sum=sumOfDigit(n);
		if(sum<=9)
		{
			System.out.println("Digit: "+sum);
			break;
		}
		n=sum;
		
	}
}
}
