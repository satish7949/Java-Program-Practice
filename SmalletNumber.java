package BasicProgram;

public class SmalletNumber 
{
	public static void main(String[] args) 
	{
		int x=100,y=20000,z=30;
		int small=x;
		if(y<small)
		{
			small=y;
		}
		else if(z<small)
		{
			small=z;
		}
		System.out.println("Smallest Number is :"+small);
	}
}
