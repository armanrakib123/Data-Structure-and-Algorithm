# Linked List
Youtube Video Link -->(https://youtu.be/njTh_OwMljA?si=2BpabroF9oImgJpq) , (https://youtu.be/R9PTBwOzceo?si=zEWox4sEyD6KbS3D)

## Introduction
--- A linked is a sequential list of nodes that hold data which point to other nodes also containing data.

## The comparison of Linked List vs Arrays
    Linked List:
1. Data Structure: Non-contiguous
2. Memory Allocation: Typically allocated one by one to individual elements
3. Insertion/Deletion: Efficient
4. Access: Sequential

    Array:
1. Data Structure: Contiguous
2. Memory Allocation: Typically allocated to the whole array
3. Insertion/Deletion: Inefficient
4. Access: Random


## Singly Linked Lists
Singly linked lists contain two "buckets" in one node; one bucket holds the data and the other bucket holds the address of the next node of the list. Traversals can be done in one direction only as there is only a single link between two nodes of the same list.

(https://www.tutorialspoint.com/data_structures_algorithms/images/singly_linked_lists.jpg)

## Doubly Linked Lists
Doubly Linked Lists contain three "buckets" in one node; one bucket holds the data and the other buckets hold the addresses of the previous and next nodes in the list. The list is traversed twice as the nodes in the list are connected to each other from both sides.

(https://www.tutorialspoint.com/data_structures_algorithms/images/doubly_linked_lists.jpg)

## Circular Linked Lists
Circular linked lists can exist in both singly linked list and doubly linked list.
Since the last node and the first node of the circular linked list are connected, the traversal in this linked list will go on forever until it is broken.

(https://www.tutorialspoint.com/data_structures_algorithms/images/circular_linked_lists.jpg)

## Design and Implementation of Singly Linked List

**1. Creation**

```java
class LinkedList { 
    Node head; 
    class Node { 
	int data; 
	Node next;  
    
	Node(int d) {
	   this.data = d; 
	   this.next = null;
	} 
    } 
}
```

**2. Insertion**

```java
public void push(Node head, int new_data) { 
//creating new node to store the new data
    Node new_node = new Node(new_data); 

//attach the new node to head
    new_node.next = head; 

//move head to start from new node
    head = new_node; 
}
```

**3. Deletion**

```java
public void deleteNode(Node head, int key){
    /*
    Allotting 2 pointers:
    prev  --> will traverse the list
    temp  --> will delete the node 
    */

    //Traverse the list until we find the data or position
    Node prev = head, temp = head;
    while(temp!=null && temp.data != key){
         prev  = temp;
         temp = temp.next;
    }

    //Unlink the node to be del
    If (temp.data!=null){
         prev.next = temp.next;
    }
    else{
          "Not found";
    }
}
```

**4. Traversal**

```java
public void printList(Node head){ 
    Node tnode = head; 
    while (tnode != null) 
    { 
       System.out.print(tnode.data+" "); 
       tnode = tnode.next; 
    } 
}
```
