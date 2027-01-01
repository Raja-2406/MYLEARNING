package linkedlist;

public class RemovingLoop {   
    private ListNode head; // This belongs to the instance
    
    private static class ListNode {
        private int data;
        private ListNode next;
        
        public ListNode (int data) {
            this.data = data;
            this.next = null; 
        }
    }

    public void createALoopInLinkedList() {
        ListNode first = new ListNode(10);
        ListNode second = new ListNode(20);
        ListNode third = new ListNode(30);
        ListNode fourth = new ListNode(40);
        ListNode fifth = new ListNode(50);
        ListNode sixth = new ListNode(60);
        ListNode seventh = new ListNode(70);

        head = first;
        first.next = second;
        second.next = third;
        third.next = fourth;
        fourth.next = fifth;
        fifth.next = sixth;
        sixth.next = seventh;
        seventh.next = fourth; // Loop created here
    }

    public void removeloop() {
        ListNode fast = head;
        ListNode slow = head;
        while(fast != null && fast.next != null) {
            fast = fast.next.next;
            slow = slow.next;
            if(slow == fast) {
                optimizeAndRemoveLoop(slow);
                return;
            }
        }
    }

    private void optimizeAndRemoveLoop(ListNode slow) {
        ListNode temp = head;
        // Move both until they meet at the start of the loop
        // Special case: if they meet at head
        if (temp == slow) {
            while (slow.next != temp) {
                slow = slow.next;
            }
        } else {
            while (temp.next != slow.next) {
                temp = temp.next;
                slow = slow.next;
            }
        }
        slow.next = null; // Break the loop
    }

    public void display() {
        ListNode current = head;
        while(current != null) {
            System.out.print(current.data + " --> ");
            current = current.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        RemovingLoop sll = new RemovingLoop();
        sll.createALoopInLinkedList();  
        sll.display();
        
        // sll.display(); // DO NOT call this here, it will cause an infinite loop!
        
        System.out.println("Removing loop...");
        sll.removeloop();
        
        System.out.println("Displaying list after removing loop:");
        sll.display();
    }
}