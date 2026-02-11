public class G_Queue_LL {

    static class Node{

        int data;
        Node next;
        
        Node(int data){
            this.data = data;
            this.next = null;
        }
    }

    static class Queue{

        static Node head = null;
        static Node tail = null;
        public static boolean isEmpty(){
            return tail == null && head == null;
        }

        public static void add(int data){
            Node newNode = new  Node(data);

            if(isEmpty()){
                head = tail = null;
                return;
            }

            tail.next = newNode;
            tail = newNode;

        }

        public static int remove(){
            
            if(isEmpty()){
                System.out.println("Queue is empty");
                return Integer.MIN_VALUE;
            }
            int val = head.data;
            if(tail == head){
                head = tail = null;
                return val;
            }
            head = head.next;
            return val;

        }
        public static int peek(){
            if(isEmpty()){
                System.out.print("Queue is empty");
                return -1;
            }
            
            return head.data;
        }

        public static void main(String args[]){

            Queue q = new  Queue();

            q.add(1);
            q.add(2);
            q.add(3);

            while(!isEmpty()){
                System.out.println(q.peek());
                q.remove();

            }
        }


    }
    
}
