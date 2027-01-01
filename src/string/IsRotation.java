package string;
import java.util.*;
public class IsRotation {

	public static void main(String[] args) {
		String s1="waterdoctor";
		String s2="erdoctorwat";
		char[] c1=s1.toCharArray();
		int n =c1.length;
		int i=0;
		while(i<n) {
			char temp=c1[0];
			for(int j=0;j<=n-2;j++) {
				c1[j]=c1[j+1];
			}
			c1[n-1]=temp;
			if(new String(c1).equals(s2)) {
				System.out.print("YEs");
				return;
			}
			i++;
		}
		System.out.print("No");
	}

}
