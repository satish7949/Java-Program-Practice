package Array;

public class SmallAndBigIn2dArray {
public static void main(String[] args) {
	int arr[][]= {{10,20,30},{40,5,60},{70,80,90}};
	
	int small=arr[0][0],big=arr[0][0];
	for(int r=0;r<=arr.length-1;r++)
	{
		for(int j=0;j<=arr[r].length-1;j++)
		{
			if(small>arr[r][j])
			{
				small=arr[r][j];
			}
			if(big<arr[r][j])
			{
				big=arr[r][j];
			}
		}
	}
	System.out.println(small);
	System.out.println(big);
}
}
