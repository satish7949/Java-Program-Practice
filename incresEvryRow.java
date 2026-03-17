package NumberPattern;

import java.util.Scanner;

public class incresEvryRow {
public static void main(String[] args) {
	Scanner sob=new Scanner(System.in);
	System.out.println("Enter number");
	int n=sob.nextInt();
	int x=1;
	for(int r=1;r<=n;r++)
	{
		for(int c=1;c<=n;c++)
		{
			System.out.print(x++ +" ");
		}
		x=r+1;
		System.out.println();
	}
}

}
