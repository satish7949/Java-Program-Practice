package BasicProgram;
import java.util.Scanner;
public class BreakupParty 
{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter any number");
		int x=sc.nextInt();
		if(x%3==0 && x%5==0)
			System.out.println("Sanju weds geeta");
		else if(x%5==0)
			System.out.println("Geeta");
		else if(x%3==0)
			System.out.println("Sanju");
		else
			System.out.println("Break-up");
	}
}
