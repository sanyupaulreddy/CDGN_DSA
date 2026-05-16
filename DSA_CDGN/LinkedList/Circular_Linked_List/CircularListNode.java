package Circular_Linked_List;

// Class name updated to match the constructor and usage
public class CircularListNode {

    int val;
    CircularListNode next;

    // Constructor name now matches the class name
    public CircularListNode(int val) {
        this.val = val;
        this.next = null;
    }

    // ===== Traversal =====
    public void traverse(CircularListNode head) {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        CircularListNode temp = head;
        do {
            System.out.print(temp.val + " ");
            temp = temp.next;
        } while (temp != head);

        System.out.println();
    }

    // ===== Insert =====
    public CircularListNode insertAtBeginning(CircularListNode head, int value) {
        CircularListNode newNode = new CircularListNode(value);

        if (head == null) {
            newNode.next = newNode;
            return newNode;
        }

        CircularListNode temp = head;

        // go to last node
        while (temp.next != head) {
            temp = temp.next;
        }

        newNode.next = head;
        temp.next = newNode;

        return newNode; // new head
    }

    public CircularListNode insertAtEnd(CircularListNode head, int value) {
        CircularListNode newNode = new CircularListNode(value);

        if (head == null) {
            newNode.next = newNode;
            return newNode;
        }

        CircularListNode temp = head;

        while (temp.next != head) {
            temp = temp.next;
        }

        temp.next = newNode;
        newNode.next = head;

        return head;
    }

    public CircularListNode insertAtPosition(CircularListNode head, int value, int pos) {
        if (pos == 0) {
            return insertAtBeginning(head, value);
        }

        // Handle case where list is empty but pos > 0
        if (head == null) {
            System.out.println("Position out of bounds");
            return null;
        }

        CircularListNode temp = head;

        // Loop checks if we hit the head again to prevent infinite cycling or wrong positioning
        for (int i = 0; i < pos - 1; i++) {
            temp = temp.next;
            if (temp == head) {
                System.out.println("Position out of bounds");
                return head;
            }
        }

        CircularListNode newNode = new CircularListNode(value);
        newNode.next = temp.next;
        temp.next = newNode;

        return head;
    }

    // ===== Delete =====
    public CircularListNode deleteFromBeginning(CircularListNode head) {
        if (head == null) return null;

        if (head.next == head) return null;

        CircularListNode temp = head;

        while (temp.next != head) {
            temp = temp.next;
        }

        CircularListNode newHead = head.next;
        temp.next = newHead;

        return newHead;
    }

    public CircularListNode deleteFromEnd(CircularListNode head) {
        if (head == null) return null;

        if (head.next == head) return null;

        CircularListNode temp = head;

        while (temp.next.next != head) {
            temp = temp.next;
        }

        temp.next = head;

        return head;
    }

    public CircularListNode deleteAtPosition(CircularListNode head, int pos) {
        if (head == null) return null;

        if (pos == 0) {
            return deleteFromBeginning(head);
        }

        CircularListNode temp = head;

        for (int i = 0; i < pos - 1 && temp.next != head; i++) {
            temp = temp.next;
        }

        if (temp.next == head) return head;

        temp.next = temp.next.next;

        return head;
    }
    
    public static void main(String[] args) {
        // Dummy node initialization removed as it is no longer required
        CircularListNode head = null;

        // Insert elements - calling methods directly via head or static wrapper if preferred
        // Since methods are instance methods, we can just use any node instance, but making them static is cleaner
        CircularListNode helper = new CircularListNode(0); 

        head = helper.insertAtBeginning(head, 4);
        head = helper.insertAtEnd(head, 8);
        head = helper.insertAtEnd(head, 15);

        System.out.println("Initial Circular List:");
        helper.traverse(head);

        // Insert at beginning
        head = helper.insertAtBeginning(head, 2);
        System.out.println("After insert at beginning:");
        helper.traverse(head);

        // Insert at end
        head = helper.insertAtEnd(head, 99);
        System.out.println("After insert at end:");
        helper.traverse(head);

        // Insert at position
        head = helper.insertAtPosition(head, 50, 2);
        System.out.println("After insert at position 2:");
        helper.traverse(head);

        // Delete from beginning
        head = helper.deleteFromBeginning(head);
        System.out.println("After delete from beginning:");
        helper.traverse(head);

        // Delete from end
        head = helper.deleteFromEnd(head);
        System.out.println("After delete from end:");
        helper.traverse(head);

        // Delete at position
        head = helper.deleteAtPosition(head, 2);
        System.out.println("After delete at position 2:");
        helper.traverse(head);
    }
}
