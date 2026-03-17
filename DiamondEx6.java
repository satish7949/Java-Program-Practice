package NumberPattern;
import java.util.Scanner;
public class DiamondEx6 {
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
				System.out.print(r+" ");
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

/*output
      1 
    2 2 2 
  3 3 3 3 3 
4 4 4 4 4 4 4 
  5 5 5 5 5 
    6 6 6 
      7
  
 */

