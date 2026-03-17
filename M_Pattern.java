package NumberPattern;

import java.util.Scanner;

public class M_Pattern {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter value");
		int n=sc.nextInt();
		for(int r=1;r<=n;r++)
		{
			for(int c=1;c<=n;c++)
			{
				if(c==1 || c==n || r==c&&r<=n/2+1 || r+c==n+1 && c>=n/2+1)
					System.out.print("*"+" ");
				else
					System.out.print(" "+" ");
			}
			System.out.println();
		}
	}
}

/*
output 

*           * 
* *       * * 
*   *   *   * 
*     *     * 
*           * 
*           * 
*           * 

*/