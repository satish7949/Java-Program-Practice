package Array;
import java.util.Scanner;

public class DeleteElementArray 
{
	static int[] deleteArray(int arr[],int in)
	{
		int brr[]=new int[arr.length-1];
		for(int r=0;r<=brr.length-1;r++)
		{
			if(r<in)
			{
				brr[r]=arr[r];
			}
			else {
				brr[r]=arr[r+1];
			}
			
		}
		
		return brr;
	}
	
	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	int n=5;
	int arr[]= {11,22,33,44,55};
	System.out.println("Enter index to delete");
	int in=sc.nextInt();
	int c[]=deleteArray(arr,in);
	for(int r=0;r<=c.length-1;r++)
	{
		System.out.println(c[r]);
	}
}
}
