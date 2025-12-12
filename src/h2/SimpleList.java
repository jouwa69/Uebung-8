package h2;

public class SimpleList {
    Node head;

    public SimpleList() {
        head = new Node(0);
    }

    public Node getFirst() {
        if (head == null) return null;
        if (head.next == null) return null;
        return head.next;
    }

    public Node getLast() {
        if (head == null) return null;
        Node current = head;
        while (current.next != null) {
            current = current.next;
        }
        return current;
    }

    public void append(int newValue) {
        Node newNode = new Node(newValue);

        if (head == null) {
            head = newNode;
            return;
        }
        Node current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
    }

    public Node findFirst(int value) {
        Node current = head;
        while (current.next != null) {
            if (current.value == value) return current;
            current = current.next;
        }
        return null;
    }

    public boolean insertAfter(int preValue, int newValue) {
        Node current = head;
        while (current != null) {
            if (current.value == preValue) {
                Node newNode = new Node(newValue);
                newNode.next = current.next;
                current.next = newNode;
                return true;
            }
            current = current.next;
        }
        return false;
    }

    public boolean delete(int value) {
        if (head == null) return false;
        if (head.value == value) {
            head = head.next;
            return true;
        }
        Node current = head;
        while (current.next != null) {
            if (current.next.value == value) {
                current.next = current.next.next;
                return true;
            }
            current = current.next;
            System.out.println("a");
        }
        return false;
    }
}

