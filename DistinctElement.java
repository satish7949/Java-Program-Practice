package Array;
import java.util.Scanner;

public class DistinctElement {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int a[]= {10,20,30,10,20,23};
		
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
				if(count==1)
				System.out.print(a[r]+" ");
			}
		}
	}
}
