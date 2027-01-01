package linkedlist;

public class InsertingValues {
	private ListNode head;
	
	private static class ListNode{
		private int data;
		private ListNode next;
		public ListNode(int data) {
			this.data=data;
			this.next=null;		}
	}
	public void start(int data) {
		ListNode newnode=new ListNode(data);
		newnode.next=head;
		head=newnode;
	}
	public void end(int data) {
		ListNode newnode=new ListNode(data);
		if(head==null) {
			head=newnode;
			return;}
		ListNode current=head;
		while(current.next!=null) {
			current=current.next;
		}
		current.next=newnode;}
	public void position(int value ,int position)
	{
		ListNode newnode=new ListNode(value);
		if(position==1) {
			newnode.next=head;
			head=newnode; 
		}else {
			ListNode previous=head;
			int count=1;
			while(count<position-1) {
				previous=previous.next;
				count++;
			}
			ListNode current=previous.next;
			previous.next=newnode;
			newnode.next=current;
		}
	}
	public void display() {
		 ListNode current=head;
		 while(current!=null) {
			 System.out.print(current.data+" -> ");
			 current=current.next;
		 }System.out.println("null");}

	public static void main(String[] args) {
		InsertingValues sll=new InsertingValues();
		//sll.start(10);
		//sll.start(20);
		//sll.end(44);
		//sll.display();
		sll.position(25,1);
		sll.display();
		sll.position(30,2);
		sll.display();
		

	}

}
