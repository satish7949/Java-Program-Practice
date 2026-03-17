package Array;
import java.util.Arrays;

public class ZigZagArray {

public static void main(String[] args) {
	int a[]= {10,20,30,40};
	int b[]= {100,200,300,400,500,600};
	int c[]=new int[a.length + b.length];
	System.out.println("Zigzag Array");
	int x=0;
	for(int r=0;r<c.length;r++)
	{
		if(r<a.length)
		{
			c[x]=a[r];
			x++;
		}
		if(r<b.length)
		{
			c[x]=b[r];
			x++;
		}
	}
	
	System.out.println("Merging two arrays....");
	for(int r=0;r<c.length;r++)
	{
		System.out.print(c[r]+" ");
	}
	System.out.println();
	System.out.println(Arrays.toString(c));
	
}
}
