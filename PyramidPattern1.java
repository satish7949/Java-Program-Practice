package NumberPattern;

import java.util.Scanner;

public class PyramidPattern1 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number");
		int n=sc.nextInt();
		int x=1;
		for(int r=1;r<=n;r++)
		{
			for(int c=1;c<=n-r;c++)
			{
			System.out.print(" "+" ");	
			}
			for(int k=1;k<=x;k++)
			{
				System.out.printf("*"+" ");
			}
			x+=2;
			System.out.println();
		}
	}
}
