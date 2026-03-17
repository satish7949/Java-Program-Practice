package Array;

public class PrintDuplicateOnly {
public static void main(String[] args) {
	int a[]= {10,20,30,10,10,20,10};
	boolean b[]=new boolean[a.length];//---->create boolean array to avoid duplicate value 
	for(int r=0;r<a.length;r++)
	{
		if(b[r]==false)
		{
			int count=1;
			for(int c=r+1;c<a.length;c++)
			{
				if(a[r]==a[c])
				{
					count++;
					b[c]=true;
				}
			}
			if(count>1 || count==1)
			{
				System.out.println(a[r]+" --> "+count);
			}
		}
	}
  }
}
