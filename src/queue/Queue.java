package queue;
import java.util.NoSuchElementException;

public class Queue {
	private ListNode front;
	private ListNode rear;
	private int length;
	
	private class ListNode{
		private int data;
		private ListNode next;
		public ListNode(int data) {
			this.data=data;
			this.next=null;
		}
	}
	
	public int length() {
		return length;
	}
	
	public boolean isEmpty() {
		return length==0;
		
	}
	
	public void enqueue(int value) {
		ListNode temp=new ListNode(value);
		if(isEmpty()) {
			front=temp;
		}
		else {
			rear.next=temp;
			
		}
		rear=temp;
		length++;
		
	}
	public int dequeue() {
		if(isEmpty()) {
			throw new NoSuchElementException("Queue is Empty");
		}
		int result=front.data;
			front=front.next;
		
		if(front==null) {
			rear=null;
		}
		length--;
	return result;
	}
	
	public int first() {
		if(isEmpty()) {
			throw new NoSuchElementException("Queue is ALready Empty");
		}
		return front.data;
	}
	public int last() {
		if(isEmpty()) {
			throw new NoSuchElementException("Queue is ALready Empty");
		}
		return rear.data;
	}
	

	public void print() {
		if(isEmpty()) {
			return;
		}
		ListNode current=front;
		while(current!=null){
			System.out.print(current.data+"-->");
		current=current.next;
		}System.out.println("null");
	}
	public static void main(String[] args) {
		Queue q=new Queue();
		q.enqueue(10);
		q.enqueue(20);
		q.enqueue(30);
		q.enqueue(40);
		q.enqueue(50);
		System.out.println(q.first());
		System.out.println(q.last());
		System.out.println(q.dequeue());
		System.out.println(q.dequeue());
		System.out.println(q.first());
		System.out.println(q.last());

	}

}
