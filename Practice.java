package NumberPattern;

public class Practice {
public static void main(String[] args) {
	int n= 5; int k=2;
	
	for(int i=1; i<=2*n-1; i++) {
		if(i<=(2*n-1)/2+1)
    {
			for(int j=1; j<=i;j++)
	{
		System.out.print(j);
	}
	}
		else
		{
			for(int a=1; a<=i-k; a++) {
				System.out.print(a);	
			}
			k=+2;
		}
		
	System.out.println();
	}
} 

}
