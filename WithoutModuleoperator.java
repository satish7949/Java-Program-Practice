package BasicProgram;

public class WithoutModuleoperator {
public static void main(String[] args) {
	int x=15;
	
	
	//First method********************************************* 
	if((x & 1) ==0)
	{
		System.out.println("Even number");
	}
	else {
		System.out.println("odd number");
	}
	
//	second method*****************************************************
	if(x/2 * 2 == x)
		System.out.println("Even number");
	else
		System.out.println("odd number");
}
}
