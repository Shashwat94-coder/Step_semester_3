package week12.assignment_problems;

class Problem3 {

    static class Node {
        String data;
        Node next;

        Node(String data) {
            this.data = data;
            this.next = null;
        }
    }

    static String find(Node head, String id) {
        int position = 1;
        int firstPosition = -1;
        int copies = 0;

        Node current = head;

        while (current != null) {
            if (current.data.equals(id)) {
                if (firstPosition == -1)
                    firstPosition = position;

                copies++;
            }

            current = current.next;
            position++;
        }

        if (copies == 0)
            return id + " not found";

        return id + " first at position " +
                firstPosition + ", copies: " + copies;
    }

    public static void main(String[] args) {
        Node head = new Node("B12");
        head.next = new Node("B07");
        head.next.next = new Node("B30");
        head.next.next.next = new Node("B07");
        head.next.next.next.next = new Node("B45");
        head.next.next.next.next.next = new Node("B07");

        System.out.println(find(head, "B07"));
        System.out.println(find(head, "B99"));
    }
}