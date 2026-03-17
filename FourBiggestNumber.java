package BasicProgram;
public class FourBiggestNumber 
{
	 public static void main(String[] args)
	 {
		int x=10;
		int y=20;
		int z=90;
		int w=12;
		int big=x;
		
		if(y>big)
			big=y;
		if(z>big)
			big=z;
		if(w>big)
			big=w;
		System.out.println(big+" Biggest Number");
	 }
}
