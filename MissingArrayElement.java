package Array;

public class MissingArrayElement {
	
	static boolean isMissing(int r, int[] a) {//-------->to ckeck value is missing or not
		
		for(int i=0;i<a.length;i++)
		{
			if(a[i]==r)
				return false;
		}
		return true;
	}
	
public static void main(String[] args) {
	int a[]= {10,2,4,8,7,1};
	int small=a[0],big=a[0];
	
	for(int r=0;r<a.length;r++)//check big and small value first
	{
		if(a[r]<small)
			small=a[r];
		
		if(a[r]>big)
			big=a[r];
	}
		
	System.out.println("Missing values in array");
	for(int r=small;r<=big;r++)
	{
		if(isMissing(r,a)==true)//------------->check missing value
			System.out.print(r+" ");
	}	
}
}
