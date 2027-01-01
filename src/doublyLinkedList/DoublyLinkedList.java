package doublyLinkedList;
import java.util.NoSuchElementException;

public class DoublyLinkedList {
	private ListNode head;
	private ListNode tail;
	private int length;
	
	
	private class ListNode{
		
		private int data;
		 private ListNode previous;
		 private ListNode next;
		 public ListNode(int data) {
			 this.data=data;
		 }}
		 
		 public  DoublyLinkedList() {
			 this.head=null;
			 this.tail=null;
			 this.length=0;
		 }
		 
		 public boolean isEmpty() {
			 return length==0;
		 }
		 public int length() {
			 return length;
		 }
		 
		 public void insertfirst(int value) {
			 ListNode newNode=new ListNode(value);
			 if(isEmpty()) {
				 head=newNode;
				 
			 }else {
				 head.previous=newNode;
			 }
			 newNode.next=head;
			 head=newNode;length++;
		 }
		 
		 
		 public void insertlast(int value) {
			 ListNode newNode= new ListNode(value);
			 if(isEmpty()) {
				 head=newNode;
			 }else {
				 tail.next=newNode;
			 }
			 newNode.previous=tail;
			 tail=newNode;
			 length++;
		 }
		 
		
		 public ListNode deletefirst(ListNode a) {
			 ListNode temp=a;
			 if(head==null) {
				 throw new NoSuchElementException(); 
			 }
			 if(head==tail) {
				 tail=null;
				 }else {
					 head.next.previous=null;
				 }
			 head=head.next;
			 temp.next=null;
			 length--;
			 return temp;
		 }

	public ListNode deletelast(ListNode a) {
		ListNode temp=tail;
		if(head==null) {
			throw new NoSuchElementException();
		}if(head==tail) {
			head=null;
			tail=null;
		}else {
			
			tail.previous.next=null;
			tail=tail.previous;
			
		}
		
		temp.previous=null;
		length--;
		return temp;
		
	}
		 
		 
	public void displayforward() {
		if(head==null) {
			return;
		}
		ListNode temp=head;
		while(temp!=null) {
			System.out.print(temp.data +"-->");
			temp=temp.next;
		}
		System.out.print("null");
	}
	public void displaybackward() {
		if(tail==null) {
			return;
		}
		ListNode temp=tail;
		while(temp!=null) {
			System.out.print(temp.data +"-->");
			temp=temp.previous;
		}
		System.out.print("null");
		
	}
	public static void main(String[] args) {
		DoublyLinkedList dll=new DoublyLinkedList();
		dll.insertlast(10);
		dll.insertlast(20);
		dll.insertlast(30);
		dll.insertlast(40);
		dll.insertlast(50);
		dll.insertlast(60);
		dll.insertlast(70);
		dll.insertlast(80);
		dll.insertlast(90);
		dll.displayforward();
		System.out.print("\n");
		dll.insertfirst(1);
		dll.insertfirst(2);
		dll.insertfirst(3);
		dll.insertfirst(4);
		dll.insertfirst(5);
		dll.insertfirst(6);
		dll.insertfirst(7);
		dll.insertfirst(8);
		dll.insertfirst(9);
		
		dll.displayforward();
		
		System.out.print("\n");
		dll.deletefirst(dll.head);
		dll.displayforward();
		System.out.print("\n");
		dll.deletelast(dll.head);
		dll.displayforward();
	}

}
