package stack;
import java.util.Stack;
public class ValidParanthesis {
	public boolean isvalid(String S) {
		Stack<Character> st=new Stack<>();
		for(char c :S.toCharArray()) {
			if(c=='('||c=='{'||c=='[') {
				st.push(c);
			}else {
				if(st.isEmpty()) {
					return false;
				}else {
					char top=st.peek();
					if(c==')' && top=='(' ||c=='}' && top=='{' ||c==']' && top=='[') {
						st.pop();
					}
					else {
						return false;
					}
				}
			}
		}
		return st.isEmpty();
	}
	

	public static void main(String[] args) {
		ValidParanthesis vp=new ValidParanthesis();
		String s="({[]})";
		if(vp.isvalid(s)) {
			System.out.print("The given string has valid Paranthesis");
		}else {
			System.out.print("The string has invalid paranthesis");
		}
		// TODO Auto-generated method stub

	}

}
