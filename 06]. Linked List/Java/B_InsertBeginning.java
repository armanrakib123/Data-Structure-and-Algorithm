package ZZZZLinkedlist;

class Node {
    int data;
    Node next;

    Node(int data){
        this.data = data;
        this.next = null;
    }
}

public class B_InsertBeginning {

    static Node insertFirst(Node head, int data){

        Node newNode = new Node(data);

        newNode.next = head;

        head = newNode;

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

        Node head = new Node(20);
        head.next = new Node(30);

        head = insertFirst(head,10);

        printList(head);
    }
}