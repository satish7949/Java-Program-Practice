package NumberPattern;
import java.util.Scanner;
public class PatternTriangle2 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number");
		int n=sc.nextInt();
		for(int r=n;r>=1;r--)
		{
			int x=1;
			for(int c=1;c<=n;c++)
			{
				if(c>=r)
					System.out.print(x++ +" ");
				else
					System.out.print(" "+" ");
			}
			System.out.println();
		}
	}
}
