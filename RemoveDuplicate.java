package Array;
import java.util.ArrayList;
public class RemoveDuplicate {
	public static void main(String[] args) {
		int a[]= {10,20,30,10,10,50,70,20,10};
		ArrayList ar=new ArrayList();
		boolean b[]=new boolean[a.length];
		for(int r=0;r<=a.length-1;r++)
		{
			if(b[r]==false)
			{
				int count=1;
				for(int c=r+1;c<=a.length-1;c++)
				{
					if(a[r]==a[c])
					{
						count++;
						b[c]=true;
					}
				}
				if(count==1)
				{
					ar.add(a[r]);
					System.out.print(a[r]+" ");
				}
			}	
		}
		System.out.println("\n"+ar);
	}
}
