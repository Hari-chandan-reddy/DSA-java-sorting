package com.dsa.sorting.cyclicsort;

import java.util.Arrays;

public class CyclicSortDemo {
    public static void main(String[] args) {
        int[] arr = {3, 5, 2, 1, 4};

        cyclicSort(arr);

        System.out.println(Arrays.toString(arr));
    }

    public static void cyclicSort(int[] arr) {
        int i = 0;
        while (i < arr.length) {
            int correctIndex = arr[i] - 1;
            if(arr[i] != arr[correctIndex]) {
                swap(arr, i, correctIndex);
            } else {
                i++;
            }
        }
    }

    public static void swap(int[] arr, int elementIndex1, int elementIndex2) {
        int temp = arr[elementIndex1];
        arr[elementIndex1] = arr[elementIndex2];
        arr[elementIndex2] = temp;
    }
}
