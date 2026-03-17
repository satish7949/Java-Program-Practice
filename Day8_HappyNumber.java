package Assignment;
import java.util.Scanner;
public class Day8_HappyNumber {
	
	static int powerSum(int dig)
	{
		int sum=0;
		while(dig>0)
		{
			int rem=dig%10;
			sum+=(rem*rem);
			dig/=10;
		}
//		System.out.println(sum);
		return sum;
	}
public static void main(String[] args) {
	Scanner sobj=new Scanner(System.in);
	System.out.println("Enter number check happy");
	int n=sobj.nextInt();
	int temp=n;
	
	while(n>0)
	{
		int res=powerSum(n);
//		System.out.println(res);
		if(res<=9)
		{
			if(res==1 || res==7)
			{
				System.out.println(temp+" is a happy number");
				break;
			}
			else {
				System.out.println(temp+" not a Happy number");
				break;			
			}
		}
		n=res;
	}
	
}

}
