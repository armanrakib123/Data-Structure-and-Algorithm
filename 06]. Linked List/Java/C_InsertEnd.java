package ZZZZLinkedlist;

class Node {

    int data;
    Node next;

    Node(int data){
        this.data = data;
        this.next = null;
    }
}

public class C_InsertEnd {

    static Node insertEnd(Node head, int data){

        Node newNode = new Node(data);

        if(head == null){
            return newNode;
        }

        Node temp = head;

        while(temp.next != null){
            temp = temp.next;
        }

        temp.next = newNode;

        return head;
    }

    static void printList(Node head){

        Node temp = head;

        while(temp != null){
            System.out.print(temp.data + " → ");
            temp = temp.next;
        }

        System.out.println("null");
    }

    public static void main(String[] args){

        Node head = new Node(10);
        head.next = new Node(20);

        head = insertEnd(head,30);

        printList(head);
    }
}
