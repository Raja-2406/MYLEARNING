package linkedlist;

public class MergingList {
	private ListNode head;
	
	private static class ListNode{
		private int data;
		private ListNode next;
		public ListNode(int data) {
			this.data=data;
			this.next=null;
		}
	}
	public static ListNode MergeNode(ListNode a,ListNode b) {
		return b;
		
	}
	public void display(ListNode a) {
		ListNode current=a;
		while(current!=null) {
			System.out.print(current.data +"-->");
			current=current.next;
		}
		System.out.print("null");
	}

	public static void main(String[] args) {
		MergingList sll=new MergingList();
		sll.head=new ListNode(2);
		ListNode first=new ListNode(4);
		ListNode second=new ListNode(6);
		ListNode thrid=new ListNode(9);
		ListNode fourth=new ListNode(10);
		ListNode fifth=new ListNode(12);
		
		sll.head.next=first;
		first.next=second;
		second.next=thrid;
		thrid.next=fourth;
		fourth.next=fifth;
		fifth.next=null;
		
		ListNode a=sll.head;
		sll.display(a);
		
		// TODO Auto-generated method stub

	}

}
