package com.dsa.sorting.cyclicsort;

import java.util.ArrayList;
import java.util.List;

public class AllMissingElements {
    public static void main(String[] args) {
        //int[] arr = {3, 1, 0};
        //int[] arr = {3, 2, 0};
        int[] arr = {4,3,2,7,8,2,3,1};


        List<Integer> ans = findDisappearedNumbers(arr);

        //System.out.println(Arrays.toString(arr));
        System.out.println(ans);
    }

    static List<Integer> findDisappearedNumbers(int[] arr) {
        int i = 0; // 4,3,2,7,8,2,3,1
        while (i < arr.length) {
            int correctIndex = arr[i] - 1;
            if (arr[i] <= arr.length && arr[i] != arr[correctIndex]) {
                swap(arr, i, correctIndex);
            } else {
                i++;
            }
        }

        List<Integer> list = new ArrayList<>();
        for(int index = 0; index < arr.length; index++) {
            if(arr[index] != index + 1) {
                list.add(index + 1);
            }
        }

        return list;
    }

    public static void swap(int[] arr, int elementIndex1, int elementIndex2) {
        int temp = arr[elementIndex1];
        arr[elementIndex1] = arr[elementIndex2];
        arr[elementIndex2] = temp;
    }
}