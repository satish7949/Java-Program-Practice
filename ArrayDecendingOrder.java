package Array;
import java.util.Scanner;
public class ArrayDecendingOrder {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter size");
		int s=sc.nextInt();
		int arr[]=new int[s];
		System.out.println("Enter "+s+" element of array");
		for(int r=0;r<arr.length;r++)
		{
			arr[r]=sc.nextInt();
		}
		for(int r=0;r<arr.length;r++)
		{
			for(int c=r+1;c<arr.length;c++)
			{
				if(arr[r]<arr[c])
				{
					int temp=arr[r];
					arr[r]=arr[c];
					arr[c]=temp;
				}
			}
		}
		for(int r=0;r<arr.length;r++)
		{
			System.out.print(arr[r]+" ");
		}
	}
}
