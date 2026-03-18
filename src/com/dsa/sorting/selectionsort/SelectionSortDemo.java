package com.dsa.sorting.selectionsort;

import java.util.Arrays;

// Select the maximum element and swap it with it's belong index.
public class SelectionSortDemo {
    public static void main(String[] args) {
        int[] arr = {2, 3, 4, 1, 5};

        selectionSort(arr);

        System.out.println(Arrays.toString(arr));
    }

    public static void selectionSort(int[] arr) {
        for(int i = 0; i < arr.length - 1; i++) {
            int last = arr.length - i - 1;
            int maxIndex = maximumElementIndex(arr, 0, last);

            swap(arr, maxIndex, last);
        }
    }

    public static int maximumElementIndex(int[] arr, int start, int last) {
        int max = start;
        for(int i = start; i <= last; i++) {
            if(arr[i] > arr[max]) {
                max = i;
            }
        }
        return max;
    }

    public static void swap(int[] arr, int element1, int element2) {
        int temp = arr[element1];
        arr[element1] = arr[element2];
        arr[element2] = temp;
    }
}
