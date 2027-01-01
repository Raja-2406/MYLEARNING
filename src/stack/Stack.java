package stack;
import java.util.EmptyStackException;
public class Stack {
	private ListNode top;
	private int length;
	
	private class ListNode {
		private int data;
		private ListNode next;
		public ListNode(int data) {
			this.data=data;
			
		}
	}
	public Stack() {
		top=null;
		length=0;
	}
	public int length() {
		return length;
	}
	public boolean isEmpty() {
		return length==0;
	}
	
	public void push(int value) {
		ListNode temp=new ListNode(value);
		temp.next=top;
		top=temp;
		length++;
		
	}
	public int pop() {
		if(top==null) {
			throw new EmptyStackException();
		}
		int result=top.data;
		top=top.next;
		length--;
		return result;
	}
	public int peek() {
		if(top==null) {
			throw new EmptyStackException();
		}
		return top.data;
		
	}
	public void display() {
		if(!isEmpty()) {
		while(top!=null) {
			System.out.print(top.data+"-->");
			top=top.next;
			
	}System.out.println("null");
		}else {
		throw new EmptyStackException();
	}
		}
	public static void main(String[] args) {
		Stack st=new Stack();
		st.push(10);
		st.push(20);
		st.push(30);
		st.push(40);
		st.push(50);
		st.push(60);
		st.push(70);
		System.out.print(st.peek());
		st.display();
		// TODO Auto-generated method stub

	}

}
