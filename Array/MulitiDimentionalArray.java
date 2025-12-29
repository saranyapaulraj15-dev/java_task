package Array;

public class MulitiDimentionalArray {

	public static void main(String[] args) {
		
		int[][] a=new int[5][5];
		
		a[0][0]=25;
		a[0][1]=64;
		a[0][2]=88;
		a[0][3]=11;
		a[0][4]=56;
		a[1][0]=87;
		a[1][1]=51;
		a[1][2]=13;
		a[1][3]=23;
		a[1][4]=25;
		a[2][0]=75;a[2][1]=90;a[2][2]=41;a[2][3]=72;a[2][4]=33;
		
		a[3][0]=89;a[3][1]=16;a[3][2]=79;a[3][3]=54;a[3][4]=70;
		
		a[4][0]=24;a[4][1]=14;a[4][2]=77;a[4][3]=86;a[4][4]=23;
		
	for(int i=0;i<5;i++)
		{
			
			for(int j=0;j<5;j++)
			{
				System.out.print(a[i][j]+" ");
			}
			System.out.println();
			
		}

	}
}