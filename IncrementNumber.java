package NumberPattern;

import java.util.Scanner;

public class IncrementNumber {
public static void main(String[] args) {
	Scanner sob=new Scanner(System.in);
	System.out.println("Enter number");
	int n=sob.nextInt();
	int x=1;
	for(int r=1;r<=n;r++)
	{
		for(int c=1;c<=r;c++)
		{
			System.out.printf("%4d",(x++));
		}
		System.out.println();
	}
}
}
