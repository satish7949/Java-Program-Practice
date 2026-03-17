package BasicProgram;

public class EvenOddBySwitch {
public static void main(String[] args) {
	int x= 6;
	switch(x%2)
	{
	case 1:
		System.out.println("Odd");
		break;
	case 0:
		System.out.println("Even");
		break;
	}
} 

}
