package NumberPattern;
import java.util.Scanner;
public class DiamondEx10 {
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
		int x=st/2+1;
		for(int k=1;k<=st;k++)
		{
			System.out.print(x+" ");
			if(k<=st/2)
			{
				x--;
			}
			else
			{
				x++;
			}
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
      1 
    2 1 2 
  3 2 1 2 3 
4 3 2 1 2 3 4 
  3 2 1 2 3 
    2 1 2 
      1 
 */
