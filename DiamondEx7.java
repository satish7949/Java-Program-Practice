package NumberPattern;
import java.util.Scanner;
public class DiamondEx7 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter value");
		int n=sc.nextInt();
		int sp=n/2,star=1;
		for(int r=1;r<=n;r++)
		{
			for(int c=1;c<=sp;c++)
			{
				System.out.print(" "+" ");
			}
			for(int k=1;k<=star;k++)
			{
				System.out.print((char)(r+64)+" ");
			}
			if(r<=n/2)
			{
				sp--;
				star+=2;
			}
			else {
				sp++;
				star-=2;
			}
			System.out.println();
		}}}
/*
 output
      A 
    B B B 
  C C C C C 
D D D D D D D 
  E E E E E 
    F F F 
      G
 
 */

