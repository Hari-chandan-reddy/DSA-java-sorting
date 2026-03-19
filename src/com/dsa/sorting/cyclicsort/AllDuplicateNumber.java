package com.dsa.sorting.cyclicsort;

/*
442. Find All Duplicates in an Array
Given an integer array nums of length n where all the integers of nums are in the range [1, n] and each integer appears at most twice, return an array of all the integers that appears twice.
You must write an algorithm that runs in O(n) time and uses only constant auxiliary space, excluding the space needed to store the output

Example 1:
Input: nums = [4,3,2,7,8,2,3,1]
Output: [2,3]

Example 2:
Input: nums = [1,1,2]
Output: [1]

Example 3:
Input: nums = [1]
Output: []
*/

import java.util.ArrayList;
import java.util.List;

public class AllDuplicateNumber {
    public static void main(String[] args) {
        int[] nums = {4,3,2,7,8,2,3,1};
        //int[] nums = {1,1,2};
        //int[] nums = {1};

        List<Integer> list = findDuplicates(nums);

        System.out.println(list);
    }

    public static List<Integer> findDuplicates(int[] nums) {
        for(int i = 0; i < nums.length; ) {
            int correctIndex = nums[i] - 1;
            if(nums[i] <= nums.length && nums[i] != nums[correctIndex]) {
                swap(nums, i, correctIndex);
            } else {
                i++;
            }
        }

        List<Integer> list = new ArrayList<>();
        for(int i = 0; i < nums.length; i++) {
            if(nums[i] != i + 1) {
                list.add(nums[i]);
            }
        }

        return list;
    }

    public static void swap(int[] nums, int first, int second) {
        int temp = nums[first];
        nums[first] = nums[second];
        nums[second] = temp;
    }
}
