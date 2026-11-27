public class IntersectionOfLinkedLists {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }
    public static Node findIntersection(Node head1, Node head2){
        Node temp = head1;
        Node temp2 = head2;
        while(temp != null){
            
            while(temp2 != null){
                if(temp2 == temp){
                    return temp;
                }
                temp2 = temp2.next;
            }
            temp2 = head2;
            temp = temp.next;
        }
        return null;
    }

    public static void main(String[] args) {

        // Common part
        Node common1 = new Node(6);
        Node common2 = new Node(7);

        common1.next = common2;

        // First Linked List
        Node head1 = new Node(4);
        head1.next = new Node(5);
        head1.next.next = common1;

        // Second Linked List
        Node head2 = new Node(1);
        head2.next = new Node(2);
        head2.next.next = new Node(3);
        head2.next.next.next = common1;

        
        Node intersectNode = findIntersection(head1, head2);
        System.out.println(intersectNode.data);

    }
}