package Array;
//WAP to count number of string element are present in the object array

public class ObjectArrayEx2 {
public static void main(String[] args) {
	Object o[]= {10.5,'A',"Satish",234,"Kumar",false,20,'B',};
	int count=0;
	for(int r=0;r<o.length;r++)
	{
		if(o[r] instanceof String)
		{
			count++;
		}
	}
	System.out.println(count);
}

}
