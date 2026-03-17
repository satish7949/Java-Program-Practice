package NumberPattern;
import java.util.Scanner;
public class DiamondEx11 {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter value");
	int n=sc.nextInt();
	int st=1;
	for(int r=1;r<=n*2;r++)
	{
		for(int c=1;c<=st;c++)
		{
			System.out.print(c+" ");
		}
		if(r<n)
		{
			st++;
		}
		else {
			st--;
		}
		System.out.println();
	}
}
}
/*
output

1 
1 2 
1 2 3 
1 2 3 4 
1 2 3 4 5 
1 2 3 4 
1 2 3 
1 2 
1 

 */