package Array;
import java.util.Scanner;

public class CountFrequency {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
//	int a[]= {10,20,30,10,20};
	int a[]= {10,20,30,40,50,80,10,20,40,10,20,30};
	
	boolean b[]=new boolean[a.length];
	
	for(int r=0;r<a.length;r++)
	{
		if(b[r]==false)
		{
			int count=1;
			for(int c=r+1;c<a.length;c++)
			{
				if(a[r]==a[c])
				{
					count++;
					b[c]=true;
				}
			}
			System.out.println(a[r]+" times--> "+count);
		}
	}
}
}
