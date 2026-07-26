package day_19_stacks_queues;

public class CircularQueueTest {
    int[] arr;
    int start;
    int end;
    int size = 0;

    CircularQueueTest() {
        this.arr = new int[10];
        this.start = 0;
        this.end = 0;
    }

    void insert(int value) {
        if (isFull()) {
            return;
        }
        arr[end++] = value;
        end = end % arr.length;
        size++;
    }

    int remove() {
        if (isEmpty()) {
            return -1;
        }
        int remove = arr[start++];
        size--;
        return remove;
    }

    boolean isEmpty() {
        return size == 0;
    }

    boolean isFull() {
        return this.size >= arr.length;
    }

    @Override
    public String toString() {
        if (isEmpty())
            return "[]";
        StringBuilder str = new StringBuilder();
        int i = start;
        do {
            str.append(arr[i]);
            i++;
            i = i % arr.length;
            if (i != end) {
                str.append(",");
            }

        } while (i != end);

        return "[" + str + "]";
    }
    int front(){
        if(isEmpty()){
            return -1;
        }
        return arr[start];
    }

    public static void main(String[] args) {
        CircularQueueTest cq = new CircularQueueTest();
        cq.insert(10);
        cq.insert(20);
        cq.insert(30);

        System.out.println(cq);
        // front
        System.out.println("First element: " + cq.front()); // 30
        System.out.println(cq); // [10, 20, 30]

        // remove
        System.out.println("Removed: " + cq.remove()); // 30
        System.out.println(cq); // [10, 20]
        System.out.println("First after remove: " + cq.front()); // 20
        System.out.println(cq); // [10, 20]
        System.out.println("Is CircularQueue empty ? " + cq.isEmpty()); // false
    }
}
