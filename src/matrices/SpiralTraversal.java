package matrices;

public class SpiralTraversal {

	/*public static void printSpiral(int [][] arr,int r,int c) {
		int i,k=0,l=0;
		while(k<r && l<c) {
			for(i=k;i<c;i++) {
				System.out.print(arr[k][i] +" ");
			}System.out.println();
			k++;
			for(i=k;i<r;i++) {
				System.out.print(arr[i][c-1]+" ");
			}System.out.println();
			c--;
			if(k<r) {
				for(i=c-1;i>=l;i--) {
					System.out.print(arr[r-1][i]+" ");
				}r--;
			}
			if(l<c) {
				for(i=r-1;i>=k;i--) {
					System.out.print(arr[i][l]+" ");
				}
			}l++;
		}
	}*/
	
	
	public static void printSpiral(int arr[][],int row,int col) {
		int i,k=0,l=0;
		int index=0;
		int [] spiralarr=new int[row*col];
		while(k<row && l<col) {
			for(i=k;i<col;i++) {
				spiralarr[index++]=arr[k][i];
			}k++;
			for(i=k;i<row;i++) {
				spiralarr[index++]=arr[i][col-1];
			}col--;
			
		}
	}
	public static void main(String[] args) {
		int [][] mat= {{1,2,3,4},{5,6,7,8},{9,10,11,12},{13,14,15,16}};
		printSpiral(mat,4,4);

	}

}
