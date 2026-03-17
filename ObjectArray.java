package Array;
//WAP to print
public class ObjectArray {
public static void main(String[] args) {
	
	Object o[]= {10.5,'A',"Satish",234,false,20,'B'};
	Integer sum=0;
	for(int r=0;r<o.length;r++)
	{
		if(o[r] instanceof Integer)
		{
			sum=sum+(Integer)o[r];
		}
	}
	System.out.println(sum);
}
}
