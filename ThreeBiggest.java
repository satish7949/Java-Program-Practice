package BasicProgram;

public class ThreeBiggest 
{
	public static void main(String[] args) {
		int x=60,y=20,z=300;
		int big=x;
		if(y>big)
		{
			big=y;
		}
		if(z>big)
		{
			big=z;
		}
		System.out.println(big+" is biggest Value");
	}
}
