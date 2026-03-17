package Array;

public class Array2dDiagonalSum {
	public static void main(String[] args) {
		int arr[][]= {{10,20,30},{40,50,60},{70,80,90}};
		
		int preDiagona=0,secDiagonal=0;
		for(int r=0;r<=arr.length-1;r++)
		{
			for(int j=0;j<=arr[r].length-1;j++)
			{
				if(r==j)
				{
					preDiagona+=arr[r][j];
				}
				if(r+j==arr.length-1)
				{
					secDiagonal+=arr[r][j];
				}
			}
		}
		System.out.println( preDiagona);
		System.out.println(secDiagonal);
	}
}
