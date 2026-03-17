package Assignment;

public class practice 
{
	static void test(int c)
	{
		int a=10;
		System.out.println(a);
	}
	static int test2(int p)
	{
		return p+10;
	}
	static boolean test3(int p)
	{
		System.out.println(p);
		if(p==20)
			return true;
		else
			return false;
	}
	
	public static void main(String[] args)
	{
	int c=20;
//	   int n=test2(c);
	   System.out.println(test3(c));
	}
}
