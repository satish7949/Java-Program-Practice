package NumberPattern;
import java.util.Scanner;
public class N_Pattermn {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter value");
	int n=sc.nextInt();
	for(int r=1;r<=n;r++)
	{
		for(int c=1;c<=n;c++)
		{
			if(c==1 || c==r || c==n)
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
*       * 
* *     * 
*   *   * 
*     * * 
*       * 

*/