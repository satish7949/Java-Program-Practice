package Assignment;
import java.util.Scanner;
public class PerfectNo {
//	prefect no---> 
//	when the given number's all factors exclude itself sum equal to original number is called perfect number;

	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter number"); 
	
	int n=sc.nextInt();
	int per=0;
	for(int r=1;r<=n/2;r++)
	{
		if(n%r==0)
		{
			per+=r;
		}
	}
	if(n==per)
	{
		System.out.println(n+" is perfect Number");
	}
	else
	{
		System.out.println(n+" is not perfect Number");
	}
}
}
