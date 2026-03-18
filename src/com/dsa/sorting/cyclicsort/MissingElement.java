package com.dsa.sorting.cyclicsort;

public class MissingElement {
    public static void main(String[] args) {
        //int[] arr = {3, 1, 0};
        int[] arr = {3, 2, 0};

        int ans = cyclicSort(arr);

        //System.out.println(Arrays.toString(arr));
        System.out.println(ans);
    }

    public static int cyclicSort(int[] arr) {
        int i = 0;
        while (i < arr.length) {
            int correctIndex = arr[i];
            if (arr[i] < arr.length && arr[i] != arr[correctIndex]) {
                swap(arr, i, correctIndex);
            } else {
                i++;
            }
        }

        for(int index = 0; index < arr.length; index++) {
            if(index != arr[index]) {
                return index;
            }
        }

        return arr.length;
    }

    public static void swap(int[] arr, int elementIndex1, int elementIndex2) {
        int temp = arr[elementIndex1];
        arr[elementIndex1] = arr[elementIndex2];
        arr[elementIndex2] = temp;
    }
}
