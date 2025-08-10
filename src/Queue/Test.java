package Queue;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Queue q=new Queue();
		q.enqueue(10);;
		q.enqueue(20);
		q.enqueue(20);
		System.out.println(q.dequeue());
		q.enqueue(20);
		
	}

}
