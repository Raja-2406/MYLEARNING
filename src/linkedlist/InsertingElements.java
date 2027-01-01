package linkedlist;

public class InsertingElements {
	private ListNode head;
	private static class ListNode {
		private int data;
		private ListNode next;

		public ListNode(int data) {
			this.data = data;
			this.next = null;
		}
	}
	public ListNode insertingInSortedList(int value) {
		ListNode newNode=new ListNode(value);
		if(head==null || head.data>=newNode.data) {
			newNode.next=head;
			head=newNode;
			return head;
		}
		ListNode current=head;
		ListNode temp=null;
		while(current!=null && current.data<newNode.data) {
			temp=current;
			current=current.next;
			
		}
		newNode.next=current;
		temp.next=newNode;
		return head;
	}
	public boolean containsloop() {
		ListNode fastptr=head;
		ListNode slowptr=head;
		while(fastptr!=null && fastptr.next!=null) {
			fastptr=fastptr.next.next;
			slowptr=slowptr.next;
			if(fastptr==slowptr) {
				return true;
			}
		}
		return false;
	}
	public ListNode deletetheNode(int value) {
		if(head==null) {
			return null;
		}
		if(head.data==value) {
			head=head.next;
			return head;
		}
		ListNode current=head;
		ListNode previous=null;
		while(current!=null && current.data!=value) {
			previous=current;
			current=current.next;
		}
		if(current==null) {
			System.out.println("The value not found in the list");
			return head;
		}
	 previous.next=current.next;
	 return head;
	}
	public void display(ListNode head) {
		if (head == null) {
			System.out.println("List is empty");
			return;
		}
		ListNode current = head;
		while (current != null) {
			System.out.print(current.data + " --> ");
			current = current.next;
		}
		System.out.println("null");
	}
	public ListNode creatingLoopedList() {
		ListNode first=new ListNode (10);
		ListNode second=new ListNode (20);
		ListNode third=new ListNode (30);
		ListNode fourth=new ListNode (40);
		ListNode fifth=new ListNode (50);
		ListNode sixth=new ListNode (60);
		head=first;
		first.next=second;
		second.next=third;
		third.next=fourth;
		fourth.next=fifth;
		fifth.next=sixth;
		sixth.next=third; // Creating a loop here
		
		return head;
	}
	
	public static void main(String[] args) {
		InsertingElements sll = new InsertingElements();
		sll.head = new ListNode(10);
		ListNode second = new ListNode(20);
		ListNode third = new ListNode(30);
		ListNode fourth = new ListNode(40);
		ListNode fifth = new ListNode(50);
		sll.head.next = second;
		second.next = third;
		third.next = fourth;
		fourth.next = fifth;
		
		sll.display(sll.head);
		sll.insertingInSortedList(35);
		sll.display(sll.head);
		sll.deletetheNode(35);
		sll.display(sll.head);
		sll.deletetheNode(60);
		sll.creatingLoopedList();
		sll.display(sll.head);
		// TODO Auto-generated method stub

	}

}
