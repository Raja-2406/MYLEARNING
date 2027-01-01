package stack;


public class StackInArray {
	private int top;
	private int arr[];

	public StackInArray(int capacity) {
		top=-1;
		arr =new int [capacity];
	}
	public StackInArray() {
	this(10);
	}
	public int size() {
		return top+1;
	}
	public boolean isfull() {
		return arr.length ==size();
	}
	public boolean isEmpty() {
		return top <0;
	}
	public void push(int value) {
		if(isfull()) {
			throw new RuntimeException("Stack is full");
		}
		top ++;
		arr[top]=value;
		
	}
	
	public int pop() {
		if(isEmpty()) {
			throw new RuntimeException("Stack is Empty");
		}
		int result=arr[top];
		top--;
		return result;
		
	}
	public int peek() {
		if(isEmpty()) {
			throw new RuntimeException("Stack is Empty");
			
		}
		return arr[top];
		
	}

	public static void main(String[] args) {
		StackInArray stack=new StackInArray(5);
		stack.push(10);
		stack.push(20);
		stack.push(30);
	    stack.push(40);
	    stack.push(50);
	    System.out.println(stack.peek());
	    		System.out.println(stack.pop());
		System.out.println(stack.peek());

	}

}
