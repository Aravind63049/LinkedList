class ListNode {
    int data;
    ListNode next;

    ListNode(int data) {
        this.data = data;
        this.next = null;
    }
}

class LinkedList1 {

    public static void print(ListNode head) {
        while (head != null) {
            System.out.print(head.data);
            if(head.next!=null){
                System.out.print("=>");
            }
            head = head.next;
        }
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};

        // Create the head node
        ListNode head = new ListNode(arr[0]);
        ListNode current = head;

        // Build the rest of the linked list
        for (int i = 1; i < arr.length; i++) {
            current.next = new ListNode(arr[i]);
            current = current.next;
        }

        // Print the linked list
        print(head);
    }
}
