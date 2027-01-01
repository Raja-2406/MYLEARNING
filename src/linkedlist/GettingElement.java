package linkedlist;

public class GettingElement {
    private ListNode head;

    private static class ListNode {
        private int data;
        private ListNode next;

        public ListNode(int data) {
            this.data = data;
            this.next = null;
        }
    }

    /**
     * Finds the N-th node from the end of the list.
     * @param head The starting node
     * @param position The N-th position from the end (1-based)
     * @return The ListNode at that position, or null if position is invalid
     */
    public ListNode getNthFromEnd(ListNode head, int position) {
        if (head == null || position <= 0) {
            return null;
        }

        ListNode refPtr = head;
        ListNode mainPtr = head;
        int count = 0;

        // Step 1: Move refPtr forward by 'position' nodes to create the gap
        while (count < position) {
            // Safety Check: If position is greater than the length of the list
            if (refPtr == null) {
                System.out.println("Position " + position + " is greater than the list size.");
                return null;
            }
            refPtr = refPtr.next;
            count++; // CRITICAL FIX: Increment count to avoid infinite loop
        }

        // Step 2: Move both pointers until refPtr reaches the very end (null)
        // FIX: Using (refPtr != null) ensures mainPtr lands exactly on the Nth node
        while (refPtr != null) {
            mainPtr = mainPtr.next;
            refPtr = refPtr.next;
        }

        return mainPtr;
    }

    public void display(ListNode head) {
        ListNode current = head;
        while (current != null) {
            System.out.print(current.data + " --> ");
            current = current.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        GettingElement sll = new GettingElement();
        
        // Initializing the list
        sll.head = new ListNode(10);
        ListNode second = new ListNode(20);
        ListNode third = new ListNode(30);
        ListNode fourth = new ListNode(40);

        sll.head.next = second;
        second.next = third;
        third.next = fourth;

        System.out.print("Current List: ");
        sll.display(sll.head);

        int n = 2;
        ListNode result = sll.getNthFromEnd(sll.head, n);

        if (result != null) {
            System.out.println(n + "nd node from the end is: " + result.data);
        }
    }
}