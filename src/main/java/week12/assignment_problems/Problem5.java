package week12.assignment_problems;

class Problem5 {

    static class Node {
        String data;
        Node next;

        Node(String data) {
            this.data = data;
            this.next = null;
        }
    }

    static class Stack {
        Node top;
        int size;

        void push(String plate) {
            Node newNode = new Node(plate);
            newNode.next = top;
            top = newNode;
            size++;

            System.out.println("push " + plate +
                    " -> top " + top.data + ", size " + size);
        }

        String pop() {
            if (isEmpty()) {
                System.out.println("pop -> stack is empty");
                return null;
            }

            String plate = top.data;
            top = top.next;
            size--;

            System.out.println("pop -> " + plate + ", size " + size);
            return plate;
        }

        String peek() {
            if (isEmpty())
                return "stack is empty";

            return top.data;
        }

        boolean isEmpty() {
            return top == null;
        }
    }

    public static void main(String[] args) {
        Stack stack = new Stack();

        stack.push("P1");
        stack.push("P2");

        System.out.println("peek -> " + stack.peek());

        stack.pop();

        stack.push("P3");

        stack.pop();
        stack.pop();
        stack.pop();

        System.out.println("isEmpty -> " + stack.isEmpty());
    }
}