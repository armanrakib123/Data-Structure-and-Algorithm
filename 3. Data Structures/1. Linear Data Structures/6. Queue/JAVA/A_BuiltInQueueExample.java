import java.util.LinkedList;
import java.util.Queue;

public class A_BuiltInQueueExample {
    public static void main(String[] args) {
        // LinkedList ক্লাস ব্যবহার করে একটি Queue তৈরি করা হলো
        Queue<String> ticketLine = new LinkedList<>();

        // 1. Enqueue (add) অপারেশন
        ticketLine.add("Person 1");
        ticketLine.add("Person 2");
        ticketLine.add("Person 3");
        
        System.out.println("Queue after adding people: " + ticketLine); // আউটপুট: [Person 1, Person 2, Person 3]

        // 2. Dequeue (remove) অপারেশন
        String servedPerson = ticketLine.remove();
        System.out.println("Served person: " + servedPerson); // আউটপুট: Person 1
        System.out.println("Queue after serving: " + ticketLine); // আউটপুট: [Person 2, Person 3]

        // 3. Peek অপারেশন
        String nextPerson = ticketLine.peek();
        System.out.println("Next person in line: " + nextPerson); // আউটপুট: Person 2

        // 4. isEmpty অপারেশন
        boolean isEmpty = ticketLine.isEmpty();
        System.out.println("Is the queue empty? " + isEmpty); // আউটপুট: false
    }
}