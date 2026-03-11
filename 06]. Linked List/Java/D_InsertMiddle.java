package ZZZZLinkedlist;

class Node {

    int data;
    Node next;

    Node(int data){
        this.data = data;
        this.next = null;
    }
}

public class D_InsertMiddle {

    static Node insertAfter(Node head, int prevValue, int data){

        Node temp = head;

        while(temp != null && temp.data != prevValue){
            temp = temp.next;
        }

        if(temp != null){

            Node newNode = new Node(data);

            newNode.next = temp.next;

            temp.next = newNode;
        }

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
        head.next.next = new Node(30);

        head = insertAfter(head,20,25);

        printList(head);
    }
}
