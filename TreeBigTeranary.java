package BasicProgram;

public class TreeBigTeranary {
public static void main(String[] args) {
	int x=10,y=20,z=30;
	int result=(x<y && x<z)?x:(y<z)?y:z;
	System.out.println(result);
}
}
