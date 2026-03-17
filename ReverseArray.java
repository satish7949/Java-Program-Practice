package Array;

import java.util.Scanner;

public class ReverseArray {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter size");
		int size=sc.nextInt();
		
		System.out.println("Enter "+size+" element");
		int arr[]=new int[size];
		for(int r=0;r<=arr.length-1;r++)
		{
			arr[r]=sc.nextInt();
		}
		
		int brr[]=new int[arr.length];
		int in=0;
		
		for(int r=arr.length-1;r>=0;r--)
		{
			brr[in]=arr[r];
			in++;
		}
		
		for(int r=0;r<=brr.length-1;r++)
		{
			System.out.print(brr[r]+" ");
		}
	}
}
