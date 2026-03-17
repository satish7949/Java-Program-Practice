package NumberPattern;

import java.util.Scanner;

public class PatternTriangle3 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number");
		int n=sc.nextInt();
		for(int r=1;r<=n;r++)
		{
			for(int c=n;c>=1;c--)
			{
				if(c<=r)
					System.out.print(c +" ");
				else
					System.out.print(" "+" ");
			}
			System.out.println();
		}
	}
}
