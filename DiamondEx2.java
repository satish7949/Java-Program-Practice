package NumberPattern;

import java.util.Scanner;

public class DiamondEx2 {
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
				System.out.print(k+" ");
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
		}
		
	}
}
/*
output
      1 
    1 2 3 
  1 2 3 4 5 
1 2 3 4 5 6 7 
  1 2 3 4 5 
    1 2 3 
      1 

*/