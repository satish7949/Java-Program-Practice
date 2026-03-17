package NumberPattern;
import java.util.Scanner;
public class DiamondEx8 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter value");
		int n=sc.nextInt();
		int sp=n/2,st=1;
		for(int r=1;r<=n;r++)
		{
			for(int c=1;c<=sp;c++)
			{
				System.out.print(" "+" ");
			}
			for(int k=1;k<=st;k++)
			{
				if(k==1 || k==st)
				System.out.print("*"+" ");
				else
					System.out.print(" "+" ");
			}
			if(r<=n/2)
			{
				sp--;
				st+=2;
			}
			else {
				sp++;
				st-=2;
			}
			System.out.println();
		}}}
/*
 output
      * 
    *   * 
  *       * 
*           * 
  *       * 
    *   * 
      * 

 
 */

