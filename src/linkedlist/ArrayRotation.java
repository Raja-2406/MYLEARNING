package linkedlist;
import java.util.Scanner;

public class ArrayRotation {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int [] arr=new int [a];
		for(int i=0;i<a;i++) {
			arr[i]=sc.nextInt();
		}
		int b=sc.nextInt();
		for(int i=0;i<a;i++) {
			if(i<b) {
			System.out.print(arr[i]+" _");
		}}
		
		// TODO Auto-generated method stub

	}

}
