package DoubleLinkedList;
public class DoubleListNode {

    int val;
    DoubleListNode prev;
    DoubleListNode next;

    public DoubleListNode(int val) {
        this.val = val;
        prev = null;
        next = null;
    }

    // ===== Traversal =====
    public void traverseFromBeginning(DoubleListNode node) {
        if (node == null) {
            System.out.println("List is empty");
            return;
        }

        while (node.prev != null) {
            node = node.prev;
        }

        while (node != null) {
            System.out.print(node.val + " ");
            node = node.next;
        }
        System.out.println();
    }

    public void traverseFromEnd(DoubleListNode node) {
        if (node == null) {
            System.out.println("List is empty");
            return;
        }

        while (node.next != null) {
            node = node.next;
        }

        while (node != null) {
            System.out.print(node.val + " ");
            node = node.prev;
        }
        System.out.println();
    }

    // ===== Insert =====
    public DoubleListNode insertAtBeginning(DoubleListNode node, int value) {
        while (node.prev != null) {
            node = node.prev;
        }

        DoubleListNode temp = new DoubleListNode(value);
        temp.next = node;
        node.prev = temp;

        return temp; // new head
    }

    public void insertAtEnd(DoubleListNode node, int value) {
        while (node.next != null) {
            node = node.next;
        }

        DoubleListNode temp = new DoubleListNode(value);
        node.next = temp;
        temp.prev = node;
    }

    public void insertAtPosition(DoubleListNode node, int value, int pos) {
        while (node.prev != null) {
            node = node.prev;
        }

        for (int i = 1; i < pos && node.next != null; i++) {
            node = node.next;
        }

        DoubleListNode temp = new DoubleListNode(value);

        temp.next = node.next;
        temp.prev = node;

        if (node.next != null) {
            node.next.prev = temp;
        }

        node.next = temp;
    }

    // ===== Delete =====
    public DoubleListNode deleteFromBeginning(DoubleListNode node) {
        while (node.prev != null) {
            node = node.prev;
        }

        if (node.next == null) return null;

        DoubleListNode newHead = node.next;
        newHead.prev = null;

        return newHead;
    }

    public void deleteFromEnd(DoubleListNode node) {
        while (node.next != null) {
            node = node.next;
        }

        if (node.prev != null) {
            node.prev.next = null;
        }
    }

    public void deleteAtPosition(DoubleListNode node, int pos) {
        while (node.prev != null) {
            node = node.prev;
        }

        for (int i = 1; i < pos && node != null; i++) {
            node = node.next;
        }

        if (node == null) return;

        if (node.prev != null) {
            node.prev.next = node.next;
        }

        if (node.next != null) {
            node.next.prev = node.prev;
        }
    }

    public static void main(String[] args) {

        DoubleListNode l1 = new DoubleListNode(4);
        DoubleListNode l2 = new DoubleListNode(8);
        DoubleListNode l3 = new DoubleListNode(15);

        // linking
        l1.next = l2;
        l2.prev = l1;

        l2.next = l3;
        l3.prev = l2;

        DoubleListNode obj = new DoubleListNode(0);

        System.out.println("Initial list:");
        obj.traverseFromBeginning(l1);

        System.out.println("Reverse:");
        obj.traverseFromEnd(l1);

        // Insert at beginning
        l1 = obj.insertAtBeginning(l1, 2);
        System.out.println("After insert at beginning:");
        obj.traverseFromBeginning(l1);

        // Insert at end
        obj.insertAtEnd(l1, 99);
        System.out.println("After insert at end:");
        obj.traverseFromBeginning(l1);

        // Insert at position
        obj.insertAtPosition(l1, 50, 2);
        System.out.println("After insert at position 2:");
        obj.traverseFromBeginning(l1);

        // Delete from beginning
        l1 = obj.deleteFromBeginning(l1);
        System.out.println("After delete from beginning:");
        obj.traverseFromBeginning(l1);

        // Delete from end
        obj.deleteFromEnd(l1);
        System.out.println("After delete from end:");
        obj.traverseFromBeginning(l1);

        // Delete at position
        obj.deleteAtPosition(l1, 2);
        System.out.println("After delete at position 2:");
        obj.traverseFromBeginning(l1);
    }
}
