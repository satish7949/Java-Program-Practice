package Assignment;

public class Day2_Assignment1 {
public static void main(String[] args) {
	for(int i=1;i<=5;i++)
	{
		System.out.println(i);
		for(int j=1;j<=5;j++)
		{
			if(j==2 || j==4)
				break;
			System.out.print(j);
		}
	}
}
}
