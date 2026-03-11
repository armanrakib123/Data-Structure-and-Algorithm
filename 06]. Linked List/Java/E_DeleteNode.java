package ZZZZLinkedlist;

class Node {

    int data;
    Node next;

    Node(int data){
        this.data = data;
        this.next = null;
    }
}

public class E_DeleteNode {

    static Node deleteNode(Node head, int key){

        if(head == null) return null;

        if(head.data == key){
            return head.next;
        }

        Node temp = head;

        while(temp.next != null && temp.next.data != key){
            temp = temp.next;
        }

        if(temp.next != null){
            temp.next = temp.next.next;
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

        head = deleteNode(head,20);

        printList(head);
    }
}
