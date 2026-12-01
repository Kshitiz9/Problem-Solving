package org.example;

import java.util.Arrays;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void selection_sort(int[] nums, int k){
        for(int i = 0; i < k - 1; i++){
            int smallest = i;
            for(int j = i + 1; j < k; j++){
                if(nums[j] < nums[smallest]){
                    smallest = j;
                }
            }
            swap(nums, i, smallest);
        }
    }
    public static void bubble_sort(int[] nums, int k){
        for(int i = 0; i < k - 1; i++){
            for(int j = 0; j < k - i - 1; j++) {
                if(nums[j] > nums[j + 1]){
                    swap(nums, j + 1, j);
                }
            }
        }
    }
    public static void swap(int[] nums, int left, int right){
        int temp = nums[left];
        nums[left] = nums[right];
        nums[right] = temp;
    }
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Total number of elements : ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.print("Enter array elements : ");
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }
        bubble_sort(arr, n);

        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }


    }
}
