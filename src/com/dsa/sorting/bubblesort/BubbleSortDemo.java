package com.dsa.sorting.bubblesort;

import java.util.Arrays;

public class BubbleSortDemo {
    public static void main(String[] args) {
        //int[] arr = {4, 3, 1, 5, 2};
        int[] arr = {1, 2, 3, 4, 5};
        bubbleSort(arr);
        System.out.println(Arrays.toString(arr));
    }

    public static void bubbleSort(int[] arr) {
        boolean isSwapped;
        for(int i = 0; i < arr.length - 1; i++) {
            isSwapped = false;
            for(int j = 1; j < arr.length - i; j++) {
                if(arr[j] < arr[j - 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j - 1];
                    arr[j - 1] = temp;

                    isSwapped = true;
                }
            }

            if(!isSwapped) {
                break;
            }
        }
    }
}