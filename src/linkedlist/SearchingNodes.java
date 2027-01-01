package linkedlist;

public class SearchingNodes {
	private ListNode head;
	
	private static class ListNode{
		private int data;
		private ListNode next;
		
		public ListNode(int data) {
			this.data=data;
			this.next=null;
		}
	}
	public  boolean searchitem(ListNode head,int value) {
		ListNode current=head;
		while(current!=null) {
		if(current.data==value) {
			return true;
		}
		current=current.next;
		
		
	}return false;
		}
	public void display() {
		ListNode current=head;
		while(current!=null) {
			System.out.print(current.data+"-->");
			current=current.next;
		}
		System.out.println("null");
	}

	public static void main(String[] args) {
		SearchingNodes sll=new SearchingNodes();
		sll.head=new ListNode(10);
		ListNode second=new ListNode(20);
		ListNode thrid=new ListNode(30);
		ListNode fourth=new ListNode(40);
		sll.head.next=second;
		second.next=thrid;
		thrid.next=fourth;
	    fourth.next=null;
	    sll.display();
	    System.out.print(sll.searchitem(sll.head,50));
		// TODO Auto-generated method stub

	}

}
