package stack;
import java.util.Stack;

public class StringReverse {
	public static String reverse(String word) {
		Stack <Character> st =new Stack<>();
		char[] chars=word.toCharArray();
		
		for (char c :chars ) {
			st.push(c);
		}
		for(int i=0;i<word.length();i++) {
			chars[i]=st.pop();
		}
		return new String(chars);
	}

	public static void main(String[] args) {
		String str="ABCD";
		System.out.println("String Before Reverse :"+str);
		
		System.out.println("String After Reversing :"+reverse(str));

	}

}
