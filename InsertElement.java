package Array;
import java.util.Scanner;

public class InsertElement {
	
	static int[] insertElement(int a[],int num,int in)
	{
		if(in<0 || in>a.length)  //here check to invalid index
			return null;
		
		int b[]=new int[a.length+1];
		b[in]=num; //------------------->direct asign to particular index
		
		for(int i=0;i<a.length;i++)//------->copy all element to old array to new array
		{
			if(i<in)
			{
				b[i]=a[i];
			}
			else {
				b[i+1]=a[i];
			}
		}
		return b;
	}
	
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter size");
	int size=sc.nextInt();
	System.out.println("enter "+size+" array element");
	int a[]=new int[size];
	for(int i=0;i<a.length;i++)
	{
		a[i]=sc.nextInt();
	}
	System.out.println("Enter the number to insert");
	int num=sc.nextInt();
	System.out.println("Enter the value to insert to index");
	int in=sc.nextInt();
	
	int c[]=insertElement(a,num,in);//------------>store all new array element
	
	if(c==null)
	{
		System.out.println("invalid index");
	}
	else {//------------------------------------>print new array with inserting value
		for(int i=0;i<c.length;i++)
		{
			System.out.print(c[i]+" ");
		}
	}
}
}
