package circularSinglyLinkedList;
import java.util.NoSuchElementException;

public class CircularSinglyLinkedLIst {
	private ListNode last;
	private int length;
	private static class ListNode{
		private int data;
		private ListNode next;
		public ListNode(int data) {
			this.data=data;
			
		}
	}
	public CircularSinglyLinkedLIst() {
		last=null;
		length=0;
	}
	public int length() {
		return length;
	}
	public boolean isEmpty() {
		return length==0;
	}
	public void createCircularLinkedList() {
		ListNode first=new ListNode(10);
		ListNode second=new ListNode(20);
		ListNode thrid=new ListNode(30);
		ListNode fourth=new ListNode(40);
		first.next=second;
		second.next=thrid;
		thrid.next=fourth;
		fourth.next=first;
		last=fourth;
		
	}
	public ListNode insertfirst(int value) {
		ListNode temp=new ListNode(value);
		if(last==null) {
			last=temp;
			
		}else {
			temp.next=last.next;
			
			
		}last.next=temp;
		length++;
		return temp;
	}
	public ListNode insertlast(int value) {
		ListNode temp=new ListNode(value);
		if(last==null) {
			last=temp;
			last.next=last;
		}else {
			temp.next=last.next;
			last.next=temp;
			last=temp;
		}
		length++;
		return temp;
	}
	public ListNode deleteFirstNode() {
		if(last==null) {
			throw new NoSuchElementException();
		}
		ListNode temp=last.next;

		if(last.next==last) {
			last=null;
			
		}else {
		last.next=temp.next;
		temp.next=null;
		}
		length--;
	return temp;}
	public void display() {
		if(last==null) {
			return;
		}
		ListNode temp=last.next;
		while(temp!=last) {
			System.out.print(temp.data+"-->");
			temp=temp.next;
		}System.out.println(temp.data);
	}

	public static void main(String[] args) {
		CircularSinglyLinkedLIst csll=new CircularSinglyLinkedLIst();
		csll.createCircularLinkedList();
		csll.display();
		csll.insertlast(01);
		csll.display();
		csll.deleteFirstNode();
		csll.display();
		
		// TODO Auto-generated method stub

	}

}
