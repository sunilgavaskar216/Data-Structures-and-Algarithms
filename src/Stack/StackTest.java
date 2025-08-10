package Stack;

public class StackTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Stack s=new Stack();
		s.push(10);
		s.push(20);
		s.push(30);
		s.printValues();
		s.pop();
		System.out.println(s.peek());
		s.printValues();
	}

}
