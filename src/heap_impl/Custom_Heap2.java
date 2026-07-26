package heap_impl;

import java.util.ArrayList;
import java.util.Comparator;

public class Custom_Heap2<T> {
    private final ArrayList<T> list;
    private final Comparator<? super T> comparator;

    public Custom_Heap2(Comparator<? super T> comparator) {
        this.list = new ArrayList<>();
        this.comparator = comparator;
    }

    @Override
    public String toString() {
        StringBuilder str = new StringBuilder();
        str.append("[");
        if (!list.isEmpty()) {
            for (T t : list) {
                str.append(t).append(", ");
            }
            if (str.length() > 2) {
                str.delete(str.length() - 2, str.length());
            }
        }
        str.append("]");
        return str.toString();
    }

    private int parent(int i) {
        return (i - 1) / 2;
    }

    private int left(int i) {
        return i * 2 + 1;
    }

    private int right(int i) {
        return i * 2 + 2;
    }

    private void downHeap(int i) {
        int left = left(i);
        int right = right(i);
        if (left >= list.size()) {
            return;
        }
        int minValue = left;
        if (right < list.size() && comparator.compare(list.get(right), list.get(left)) < 0) {
            minValue = right;
        }
        if (comparator.compare(list.get(i), list.get(minValue)) > 0) {
            swap(i, minValue);
            downHeap(minValue);
        }
    }

    private void upHeap(int i) {
        if (i == 0) {
            return;
        }
        int parent = parent(i);
        if (parent >= 0 && comparator.compare(list.get(parent), list.get(i)) > 0) {
            swap(parent, i);
            upHeap(parent);
        }

    }

    public void insert(T obj) {
        list.add(obj);
        upHeap(list.size() - 1);
    }

    public T remove() {
        T temp = list.get(0);
        T remove = list.remove(list.size() - 1);
        if (!list.isEmpty()) {
            list.set(0, remove);
            downHeap(0);
        }
        return temp;
    }

    public ArrayList<T> heapSort() {
        ArrayList<T> result = new ArrayList<>();

        while (!list.isEmpty()) {
            result.add(remove());
        }
        return result;
    }

    private void swap(int f, int l) {
        T temp = list.get(f);
        list.set(f, list.get(l));
        list.set(l, temp);
    }

    public static void main(String[] args) {
        Custom_Heap2<String> names = new Custom_Heap2<>(Comparator.naturalOrder());
//        Custom_Heap2<String> names = new Custom_Heap2<>(Comparator.reverseOrder());
        names.insert("Sunil");
        names.insert("Ganesh");
        names.insert("Ramesh");
        names.insert("Vijay");
        System.out.println(names);
        ArrayList<String> result = names.heapSort();
        System.out.println(result);
    }
}
