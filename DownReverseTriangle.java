package NumberPattern;

import java.util.Scanner;

public class DownReverseTriangle {
public static void main(String[] args) {
	Scanner sob=new Scanner(System.in);
	System.out.println("Enter number");
	int n=sob.nextInt();
	for(int r=1;r<=n;r++)
	{
		for(int c=n;c>=r;c--)
		{
			System.out.print("*"+" ");
		}
		System.out.println();
	}
}
}


/*
output
 
* * * * * 
* * * * 
* * * 
* * 
* 

*/