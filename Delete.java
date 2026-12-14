package DSA;

class Node {
    int data;
    Node prev, next;

    Node(int d) {
        data = d;
        prev = null;
        next = null;
    }
}

class doublylinkedlist {

    Node head, tail;

    // Insert at End
    void insert(int d) {
        Node newNode = new Node(d);

        if (head == null) {
            head = tail = newNode;
            return;
        }

        tail.next = newNode;
        newNode.prev = tail;
        tail = newNode;
    }

    // Print Forward
    void printForward() {
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + "<->");
            temp = temp.next;
        }

        System.out.println("Null");
    }

    // Print Backward
    void printBackward() {
        Node temp = tail;

        while (temp != null) {
            System.out.print(temp.data + "<->");
            temp = temp.prev;
        }

        System.out.println("Null");
    }

    // Insert at Beginning
    void insertBegin(int d) {
        Node newNode = new Node(d);

        if (head == null) {
            head = tail = newNode;
            return;
        }

        newNode.next = head;
        head.prev = newNode;
        head = newNode;
    }

    // Insert at Middle / Specific Position
    void insertMiddle(int d, int pos) {

        if (pos <= 1) {
            insertBegin(d);
            return;
        }

        Node temp = head;

        for (int i = 1; i < pos - 1 && temp != null; i++) {
            temp = temp.next;
        }

        if (temp == null) {
            System.out.println("Invalid position");
            return;
        }

        if (temp == tail) {
            insert(d);
            return;
        }

        Node newNode = new Node(d);

        newNode.next = temp.next;
        newNode.prev = temp;

        temp.next.prev = newNode;
        temp.next = newNode;
    }

    // Delete at Beginning
    void deleteBegin() {

        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        if (head == tail) {
            head = tail = null;
            return;
        }

        head = head.next;
        head.prev = null;
    }

    // Delete at End
    void deleteEnd() {

        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        if (head == tail) {
            head = tail = null;
            return;
        }

        tail = tail.prev;
        tail.next = null;
    }

    // Delete at Middle / Specific Position
    void deleteMiddle(int pos) {

        if (head == null || pos < 1) {
            System.out.println("Invalid position");
            return;
        }

        if (pos == 1) {
            deleteBegin();
            return;
        }

        Node temp = head;

        for (int i = 1; i < pos && temp != null; i++) {
            temp = temp.next;
        }

        if (temp == null) {
            System.out.println("Invalid position");
            return;
        }

        if (temp == tail) {
            deleteEnd();
            return;
        }

        temp.prev.next = temp.next;
        temp.next.prev = temp.prev;
    }
}

public class Delete {

    public static void main(String[] args) {

        doublylinkedlist list = new doublylinkedlist();

        list.insert(10);
        list.insert(20);
        list.insert(30);
        list.insert(40);

        list.insertBegin(5);

        list.insertMiddle(25, 4);

        System.out.println("Forward:");
        list.printForward();

        System.out.println("Backward:");
        list.printBackward();

        list.deleteBegin();
        list.deleteEnd();
        list.deleteMiddle(2);

        System.out.println("After deletion:");

        list.printForward();

        System.out.println("Backward:");

        list.printBackward();
    }
}