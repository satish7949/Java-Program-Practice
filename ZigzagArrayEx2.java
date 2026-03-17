package Array;
import java.util.Scanner;

public class ZigzagArrayEx2 {
	
	static int[] zigZagFormate(int a[],int b[])
	{
		 int z[]=new int[a.length+b.length];
		 int k=0;
		 for(int r=0;r<a.length||r<b.length;r++)//-------->remove number of iteration 
		 {
			 if(r<a.length)
			 {
				 z[k]=a[r];
				 k++;
			 }
			 if(r<b.length)
			 {
				 z[k]=b[r];
				 k++;
			 }
		 }
		 return z; 
	 }
 
 public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter size 1 array");
	int size1=sc.nextInt();
	int x[]=new int[size1];
	for(int r=0;r<x.length;r++)
	{
		x[r]=sc.nextInt();
	}
	
	System.out.println("Enter size 2 array");
	int size2=sc.nextInt();
	int y[]=new int[size2];
	for(int r=0;r<y.length;r++)
	{
		y[r]=sc.nextInt();
	}
	
	int c[]= zigZagFormate(x,y);//------------->call the method zigzag array
	
	for(int r=0;r<c.length;r++)
	{
		System.out.print(c[r]+" ");
	}
}
}
