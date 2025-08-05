public class SinglyLinkedListPractice {

    class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    //  Singly Linked List class
    public class SinglyLinkedList {
        Node head;

        public void insertAtEnd(int data) {
            Node newNode = new Node(data);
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

        public void insertAtBeginning(int data) {
            Node newNode = new Node(data);
            newNode.next = head;
            head = newNode;
        }

        public void deleteFromBeginning() {
            if (head != null)
                head = head.next;
        }

        public void deleteFromEnd() {
            if (head == null || head.next == null) {
                head = null;
                return;
            }
            Node current = head;
            while (current.next.next != null) {
                current = current.next;
            }
            current.next = null;
        }


        public boolean search(int value) {
            Node current = head;
            while (current != null) {
                if (current.data == value)
                    return true;
                current = current.next;
            }
            return false;
        }

        public void display() {
            Node current = head;
            while (current != null) {
                System.out.print(current.data + " → ");
                current = current.next;
            }
            System.out.println("null");
        }
    }

    public static void main(String[] args) {
        SinglyLinkedListPractice outer = new SinglyLinkedListPractice();
        SinglyLinkedListPractice.SinglyLinkedList list = outer.new SinglyLinkedList();

        list.insertAtEnd(10);
        list.insertAtEnd(20);
        list.insertAtBeginning(5);

        list.display();

        list.deleteFromBeginning();
        list.deleteFromEnd();

        list.display();

        System.out.println("Search 10: " + list.search(10));
        System.out.println("Search 99: " + list.search(99));
    }
}
