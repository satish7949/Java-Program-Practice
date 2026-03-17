package NumberPattern;

import java.util.Scanner;

public class IncreasingPatternby2 {
public static void main(String[] args) {
	Scanner sobj=new Scanner(System.in);
	System.out.println("Enter n value");
	int n=sobj.nextInt();
	int x=1;
	for(int r=1;r<=n;r++)
	{
		for(int c=1;c<=n;c++)
		{
			System.out.printf("%4d",(x));
			x+=2;
		}
		x=x;
		System.out.println();
	}
}
}

/*output
   1   3   5   7   9
  11  13  15  17  19
  21  23  25  27  29
  31  33  35  37  39
  41  43  45  47  49 
  
 */
