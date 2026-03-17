package NumberPattern;

import java.util.Scanner;

public class NumberPatternReverse {
public static void main(String[] args) {
	Scanner sob=new Scanner(System.in);
	System.out.println("Enter number");
	int n=sob.nextInt();
	for(int r=1;r<=n;r++)
	{
		for(int c=r;c>=1;c--)
		{
			System.out.print(c+" ");
		}
		System.out.println();
	}
}
}
