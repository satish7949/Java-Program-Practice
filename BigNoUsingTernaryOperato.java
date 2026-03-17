package BasicProgram;

public class BigNoUsingTernaryOperato
{
	public static void main(String[] args) 
	{
	 int x=10,y=20;
	 System.out.println("Biggest number :"+((x>y) ? x :y));
	 
	 String big=(x>y)?("x is big number"):("y is big number");
	 System.out.println(big);
	}
}
