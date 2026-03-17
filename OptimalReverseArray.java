package Array;
import java.util.Scanner;
public class OptimalReverseArray {
	static int[] reverse(int arr[]) {
		int i=0,j=arr.length-1;
		while(i<j){
//		-------->first approach <---------------
//			arr[i]=arr[i]+arr[j];
//			arr[j]=arr[i]-arr[j];
//			arr[i]=arr[i]-arr[j];
//			i++;
//			j--;	
//	   ---------> Second Approach <------------
			int temp=arr[i];
			arr[i]=arr[j];
			arr[j]=temp;
			i++;
			j--;
		}
		return arr;
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter size");
		int size=sc.nextInt();
		int arr[]=new int[size];
		System.out.println("Enter " +size+" element");
		for(int r=0;r<=arr.length-1;r++){
			arr[r]=sc.nextInt();
		}
		reverse(arr);
		System.out.println("After reverse");
		for(int r=0;r<=arr.length-1;r++){
			System.out.print(arr[r]+" ");
		}
	}
}
