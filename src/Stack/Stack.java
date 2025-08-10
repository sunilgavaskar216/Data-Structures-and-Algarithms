package Stack;

public class Stack {
	private int[] arr;
	private int top;
	private int size=5;

	Stack() {
		this.arr = new int[5];
		this.top=-1;
	}
	public void push(int data) {
		top++;
		if(top<size) {
			arr[top]=data;
		}else {
			throw new RuntimeException("StackOverFlow");
		}
	}
	public int pop() {
		if(top>-1) {
			return arr[top--];
		}else {
			throw new RuntimeException("StackUnderFlow");
		}
	}
	public int peek() {
		if(top>-1) {
			return arr[top];
		}else {
			throw new RuntimeException("StackUnderFlow");
		}
	}
	public void printValues() {
		if(top>-1) {
			for(int i=0;i<=top;i++) {
				System.out.print(arr[i]+" ");
			}
			System.out.println();
		}else {
			throw new RuntimeException("Stack is Empty");
		}
	}
}
