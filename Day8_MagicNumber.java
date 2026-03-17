package Assignment;
// 
import java.util.Scanner;

public class Day8_MagicNumber {
	
	static int digitOfSum(int n)
	{
		int sum=0,rem=0;
		while(n>0)
		{
			rem=n%10;
			sum+=rem;
			n/=10;
		}
		return sum;
	}
	
public static void main(String[] args) {
	Scanner sobj=new Scanner(System.in);
	System.out.println("Enter number");
	int n=sobj.nextInt();
	int temp=n;
	while(n>0)
	{
		int res=digitOfSum(n);
		if(res<=9)
		{
			if(res==1)
			{
				System.out.println(temp+" is a magic number");
				break;
			}
			else
			{
				System.out.println(temp+" not a magic number");
				break;
			}
		}
		n=res;
	}
}
}
