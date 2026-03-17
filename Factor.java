package BasicProgram;

public class Factor {
public static void main(String[] args) {
	int x=500;
// ****************************************	First method 
	for(int r=1;r<=500;r++)
	{
		if(x%r==0)
			System.out.print(r+" ");
	}
//*********************************	Second method
	System.out.println();
	for(int r=1;r<=x/2;r++)
	{
		if(x%r==0)
		System.out.print(r+" ");
	}
	System.out.println(x);
	}
}
