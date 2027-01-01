package linkedlist;

public class ReversingList {

    private ListNode head;    
    private static class ListNode {
        private int data;
        private ListNode next;
        public ListNode(int data){
            this.data = data;
            this.next = null;            
        }
    }

    public ListNode reverse(ListNode head) {
        if(head == null) {
            return head;
        }
        ListNode current = head;
        ListNode previous = null;
        ListNode next = null;
        while(current != null) {
            next = current.next;
            current.next = previous;
            previous = current;
            current = next;
        }
        return previous; // This is the new head
    }
    
    public void display(ListNode head) {
        ListNode current = head;
        while(current != null) {
            System.out.print(current.data + "-->");
            current = current.next;
        }
        System.out.println("null");
    }

    public static void main (String[] args) {
        ReversingList sll = new ReversingList();
        
        // 1. Properly initialize the list
        sll.head = new ListNode(44);
        ListNode second = new ListNode(10);
        ListNode third = new ListNode(20);
        ListNode fourth = new ListNode(30);
        
        sll.head.next = second;
        second.next = third;
        third.next = fourth;
        
        System.out.println("Original List:");
        sll.display(sll.head);
        
        // 2. Reverse the list and update the class head
        ListNode reversed= sll.reverse(sll.head);
        
        System.out.println("Reversed List:");
        sll.display(reversed);
    }
}