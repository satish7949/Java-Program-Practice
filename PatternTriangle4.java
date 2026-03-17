package NumberPattern;

import java.util.Scanner;

public class PatternTriangle4 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number");
		int n=sc.nextInt();
		for(int r=1;r<=n;r++)
		{
			for(int c=1;c<=r;c++)
			{
				System.out.print((char)(c+64)+" ");
			}
			System.out.println();
		}
	}
}
