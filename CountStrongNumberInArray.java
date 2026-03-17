package Array;
import java.util.Scanner;

public class CountStrongNumberInArray {
	static int factorial(int rem) {
		int fact=1;
		for(int r=2;r<=rem;r++)
		{
			fact*=r;
		}
		return fact;
	}
	
	static boolean isStrong(int n) {
		int sum=0,temp=n;
	    while(n>0)
	    {
	    	int rem=n%10;
	    	int fact=factorial(rem);
	    	sum+=fact;
	    	n/=10;
	    }
		return sum==temp;
	}
 
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter array size");
	int size=sc.nextInt();
	int arr[]=new int[size];
	System.out.println("Enter "+size+" element ");
	for(int r=0;r<arr.length;r++)
	{
		arr[r]=sc.nextInt();
	}
	int count=0;
	for(int r=0;r<arr.length;r++)
	{
		if(isStrong(arr[r]))
			count++;
	}
	System.out.println(count);
	
}


}
