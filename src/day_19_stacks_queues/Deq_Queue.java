package day_19_stacks_queues;

import java.util.ArrayDeque;
import java.util.Deque;

public class Deq_Queue {

	public static void main(String[] args) {
		Deque<Integer> deq = new ArrayDeque<>();
		deq.add(11);
		deq.add(12);
		deq.add(10);
		deq.add(12);
		deq.add(12);
		deq.add(13);
		
		System.out.println(deq);
		deq.addLast(50);
		System.out.println(deq);
		deq.addFirst(50);
		System.out.println(deq);
		deq.removeFirst();
		System.out.println(deq);
		deq.removeLast();
		System.out.println(deq);
		deq.removeLastOccurrence(12);
		System.out.println(deq);
		deq.removeFirstOccurrence(12);
		System.out.println(deq);
		
	}
}
