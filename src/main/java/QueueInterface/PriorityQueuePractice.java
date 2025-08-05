package QueueInterface;

import java.util.PriorityQueue;

public class PriorityQueuePractice {

    public static void main(String[] args){
        PriorityQueue<Integer> pq=new PriorityQueue<>();

        for(int i=0;i<5;i++){
            pq.add(i);
        }
        System.out.println(pq);

        pq.poll();
        System.out.println(pq);

        System.out.println(pq.peek());

        if(!pq.contains(0)){
            System.out.println("Does not contain element.");
        }

        pq.clear();
        System.out.println(pq);
        System.out.println(pq.peek());
    }
}
