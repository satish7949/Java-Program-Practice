package Array;
import java.util.Arrays;

public class MergeTwoArrayInSortedFormate {
	public static void main(String[] args) {
		int a[]= {1,3,6};
		int b[]= {2,4,7,8};
		int c[]=new int[a.length + b.length];
		System.out.println("Merging two array in sorted formate \n ");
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
			for(int j=r+1;j<c.length;j++)
			{
				if(c[r]>c[j])
				{
				int temp=c[r];
				c[r]=c[j];
				c[j]=temp;
				}
			}
		}
		for(int r=0;r<c.length;r++)
		{
			System.out.print(c[r]+" ");
		}
	}
}
