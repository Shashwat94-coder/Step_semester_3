package week12.assignment_problems;

class Problem4 {

    static class Node {
        String data;
        Node next;

        Node(String data) {
            this.data = data;
            this.next = null;
        }
    }

    static Node removeFirst(Node head, String booking) {

        if (head == null)
            return null;

        if (head.data.equals(booking))
            return head.next;

        Node current = head;

        while (current.next != null) {
            if (current.next.data.equals(booking)) {
                current.next = current.next.next;
                return head;
            }

            current = current.next;
        }

        return head;
    }

    static boolean contains(Node head, String booking) {
        while (head != null) {
            if (head.data.equals(booking))
                return true;

            head = head.next;
        }

        return false;
    }

    static void printBookings(Node head) {
        while (head != null) {
            System.out.print(head.data + " -> ");
            head = head.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        Node head = new Node("104");
        head.next = new Node("101");
        head.next.next = new Node("107");
        head.next.next.next = new Node("101");

        String booking = "101";

        if (contains(head, booking)) {
            head = removeFirst(head, booking);
        } else {
            System.out.println(booking + " not found");
        }

        printBookings(head);
    }
}