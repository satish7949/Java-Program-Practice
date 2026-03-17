package NumberPattern;
import java.util.Scanner;
public class DiamondEx4 {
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
				System.out.print((r%2)+" ");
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
    0 0 0 
  1 1 1 1 1 
0 0 0 0 0 0 0 
  1 1 1 1 1 
    0 0 0 
      1 
*/
