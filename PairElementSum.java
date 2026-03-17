package Array;
import java.util.Scanner;

public class PairElementSum {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter array size");
	int n=sc.nextInt();
	System.out.println("Enter"+n+" array element");
	int arr[]=new int[n];
	for(int r=0;r<arr.length;r++)
	{
		arr[r]=sc.nextInt();
	}
//	int n=6;
//	int a[]= {5,2,0,1,4,3,6};
	System.out.println("enter search pair sum");
	int num=sc.nextInt();
	
	for(int r=0;r<arr.length;r++)
	{
		for(int c=r+1;c<arr.length;c++)
		{
			if(arr[r]+arr[c]==n)
			{
				System.out.println(arr[r]+" "+arr[c]);
			}
		}
	}
}
}
