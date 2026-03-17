package BasicProgram;

public class Withdrow {
public static void main(String[] args) {
	double bal=10000;
	double with=1500;
	if(bal>=with)
	{
		System.out.println("Withdrow successfull");
		bal -= with;
		System.out.println("Remaining "+bal);
	}
	else {
		System.out.println("Insuficient balance.... Fail");
	}
}
}
