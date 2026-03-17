package NumberPattern;

import java.util.Scanner;

public class IncreasingPattern {
public static void main(String[] args) {
	Scanner sobj=new Scanner(System.in);
	System.out.println("Enter n value");
	int n=sobj.nextInt();
	int x=1;
	for(int r=1;r<=n;r++)
	{
		for(int c=1;c<=n;c++)
		{
			System.out.printf("%4d",x++);
		}
		System.out.println();
	}
}
}
/*output
 
   1   2   3   4   5
   6   7   8   9  10
  11  12  13  14  15
  16  17  18  19  20
  21  22  23  24  25
  
 */
