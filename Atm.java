package BasicProgram;
import java.util.Scanner;
public class Atm {
 public static void main(String[] args) {
	int pin=1234;
	double balance=20000;
	double with=2000;
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter pin");
	int val=sc.nextInt();
	if(val==pin)
	{
		if(with<=balance)
		{
			System.out.println("Withdrow Successfull");
			System.out.println((balance-with)+ " is remaining");
		}
		else
		{
			System.out.println("Insuficient balance");
		}
	}
	else
	{
		System.out.println("Invalid pin");
	}
} 
 
}
