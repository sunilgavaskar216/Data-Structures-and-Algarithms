package PRATICE_ALGARITHMS;

import java.util.Arrays;

public class AllSortings {

    public static void main(String[] args) {
        AllSortings obj = new AllSortings();
        int[] arr = new int[]{5, 1, 9, 3, 2, 7, 4, 6, 8};
//        obj.bubbleSort(arr);
//        obj.selectionSort(arr);
//        obj.insertionSort(arr);
//        obj.mergeSort(arr, 0, arr.length - 1);
        obj.quickSort(arr,0,arr.length-1);
        System.out.println(Arrays.toString(arr));
    }
//      QUICK SORT START

    void quickSort(int[] arr, int low, int high) {

        if (low >= high) {
            return;
        }
        int s = low;
        int e = high;
        int mid = (low + high) / 2;
        int pivot = arr[mid];

        while (s <= e) {

            while (arr[s] < pivot) {
                s++;
            }
            while (arr[e] > pivot) {
                e--;
            }

            if (s <= e) {
                swap(arr, s, e);
                s++;
                e--;
            }
        }
        quickSort(arr, low, e);
        quickSort(arr, s, high);
    }
//      QUICK SORT END


//      MERGE SORT START

    void mergeSort(int[] arr, int left, int right) {
        if (left == right) {
            return;
        }
        int mid = (left + right) / 2;
        mergeSort(arr, left, mid);
        mergeSort(arr, mid + 1, right);

        merge(arr, left, right, mid);
    }

    void merge(int[] arr, int left, int right, int mid) {
        int leftArrSize = mid - left + 1;
        int rightArrSize = right - mid;

        int[] first = new int[leftArrSize];
        int[] last = new int[rightArrSize];

        for (int i = 0; i < first.length; i++) {
            first[i] = arr[left + i];
        }
        for (int i = 0; i < last.length; i++) {
            last[i] = arr[mid + 1 + i];
        }
        int i = 0, j = 0, k = left;
        while (i < first.length && j < last.length) {
            if (first[i] < last[j]) {
                arr[k++] = first[i++];
            } else {
                arr[k++] = last[j++];
            }
        }
        while (i < first.length) {
            arr[k++] = first[i++];
        }
        while (j < last.length) {
            arr[k++] = last[j++];
        }
    }

    //      MERGE SORT END
    void insertionSort(int[] arr) {

        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;

            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    void selectionSort(int[] arr) {

        int min = 0;
        for (int i = 0; i < arr.length; i++) {
            min = i;

            for (int j = i + 1; j < arr.length; j++) {

                if (arr[j] < arr[min]) {
                    min = j;
                }
            }
            swap(arr, i, min);
        }
    }

    void bubbleSort(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[i]) {
                    swap(arr, i, j);
                }
            }
        }
    }

    private void swap(int[] arr, int first, int last) {
        int temp = arr[first];
        arr[first] = arr[last];
        arr[last] = temp;
    }
}
