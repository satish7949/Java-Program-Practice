package Array;
import java.util.Arrays;

public class MergeTwoArray {
	public static void main(String[] args) {
		int a[]= {10,20,30,40};
		int b[]= {50,60,70,80,90,200};
		int c[]=new int[a.length + b.length];
		System.out.println("Merging two array");
		int x=0;
		for(int r=0;r<c.length;r++)
		{
			if(r<a.length)
			{
				c[r]=a[r];
			}
			else{
				c[r]=b[x];
				x++;
			}
		}
		for(int r=0;r<c.length;r++)
		{
			System.out.print(c[r]+" ");
		}
		System.out.println();
		System.out.println(Arrays.toString(c));
	}
}
