public class DoublyLinkedListPractice {

    class Node {
        int data;
        Node next;
        Node prev;

        Node(int data) {
            this.data = data;
            this.next = null;
            this.prev=null;
        }
    }

    public class DoublyLinkedList{
        Node head;
        Node tail;

        public void insertAtBeginning(int data) {
            Node newNode = new Node(data);
            if (head == null) {
                head = tail = newNode;
                return;
            }
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }

        public void insertAtEnd(int data) {
            Node newNode = new Node(data);
            if (tail == null) {
                head = tail = newNode;
                return;
            }
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }

        public void deleteFromBeginning() {
            if (head == null) return;
            if (head == tail) {
                head = tail = null;
                return;
            }
            head = head.next;
            head.prev = null;
        }

        public void deleteFromEnd() {
            if (tail == null) return;
            if (head == tail) {
                head = tail = null;
                return;
            }
            tail = tail.prev;
            tail.next = null;
        }

        public void display() {
            Node current = head;
            while (current != null) {
                System.out.print(current.data + " ⇄ ");
                current = current.next;
            }
            System.out.println("null");
        }

    }
    public static void main(String[] agrs){
        DoublyLinkedListPractice outer=new DoublyLinkedListPractice();
        DoublyLinkedListPractice.DoublyLinkedList dll= outer.new DoublyLinkedList();

        dll.insertAtBeginning(10);
        dll.insertAtBeginning(20);
        dll.insertAtBeginning(30);

        dll.display();

        dll.deleteFromBeginning();
        dll.deleteFromEnd();

        dll.display();
    }
}
