public class DeleteNAfterMNodes {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }


    static void printList(Node head) {
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }

        System.out.println("null");
    }
    static Node travelAndDelete(Node head, int m, int n){
        int travelC = 0;
        Node newHead = new Node(-1);
        Node newList = newHead;
        Node temp = head;
        while(temp != null){
            for (int i = 1; i < m && temp != null; i++) {   //travel n nodes
                temp = temp.next;
            }
            if (temp == null){
                return head;
            }
            Node curr = temp.next;
            for (int i = 1; i <= n && curr != null; i++) { // Jump exactly n times after m nodes
                curr = curr.next;
            }
            temp.next = curr;   //Link travelled nodes after the deleted nodes

            temp = curr;    //jump after the deleted nodes
        }
        return head;
    }
    public static void main(String[] args) {

        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        head.next.next.next.next = new Node(5);
        head.next.next.next.next.next = new Node(6);
        head.next.next.next.next.next.next = new Node(7);
        head.next.next.next.next.next.next.next = new Node(8);
        head.next.next.next.next.next.next.next.next = new Node(9);
        head.next.next.next.next.next.next.next.next.next = new Node(10);

        int M = 3;
        int N = 3;

        System.out.println("Original List:");
        printList(head);

        head = travelAndDelete(head, M, N);

        System.out.println("Modified List:");
        printList(head);
    }
}