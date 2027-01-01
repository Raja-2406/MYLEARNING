package stack;
import java.util.Stack;
public class NextGreaterElement {
	
	public int[] nextGreaterElement(int [] arr) {
		int [] result=new int [arr.length];
		Stack<Integer> st=new Stack<>();
		for(int i=arr.length-1;i>=0;i--) {
			if(!st.isEmpty()) {
				while(!st.isEmpty() && st.peek() < arr[i]) {
					st.pop();
				}
			}
			if(st.isEmpty()) {
				result[i]=-1;
			}else {
				result[i]=st.peek();
			}
			st.push(arr[i]);
		}
		return result;
		
	}

	public static void main(String[] args) {
		int [] arr= {10,20,30,40,50};
		NextGreaterElement nge=new NextGreaterElement();
		int [] result=nge.nextGreaterElement(arr);
		for(int i=0;i<result.length;i++) {
			System.out.print(result[i]+" ");
		}
		
		// TODO Auto-generated method stub

	}

}
