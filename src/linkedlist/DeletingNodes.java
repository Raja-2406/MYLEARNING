package linkedlist;

public class DeletingNodes {
	private ListNode head;	
	private static class ListNode{
		private int data;
		private ListNode next;
		public ListNode(int data){
			this.data=data;
			this.next=null;			
		}
	}
	public ListNode deletenodes(int position) {
		if (head==null||head.next==null) {
			return head;
		}
		ListNode previous=head;
		int count=1;
		while(count<position-1) {
			previous=previous.next;
			count++;
		}
		ListNode current=previous.next;
		previous.next=current.next;
		
		return previous;
		
	}
	public void display() {
		ListNode current=head;
		while(current.next != null) {
			System.out.print(current.data+"-->");
			current=current.next;
		}
		System.out.println("null");
	}
	public static void main (String[] args) {
		DeletingNodes sll = new DeletingNodes();
		sll.head       =          new ListNode(44);
		ListNode second=   new ListNode(10);
		ListNode thrid =   new ListNode(20);
		ListNode fourth=   new ListNode(30);
		ListNode fifth=new ListNode(50);
		ListNode sixth=new ListNode(60);
		sll.head.next  =second;
		second.next    =thrid;
		thrid.next     =fourth;
		fourth.next    =fifth;
		fifth.next=sixth;
		sixth.next=null;
		sll.display();
		sll.deletenodes(1);
		sll.display();
		sll.deletenodes(3);
		sll.display();
		}

}
