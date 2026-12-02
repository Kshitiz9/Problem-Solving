package org.example;

import java.util.PriorityQueue;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static int KthLargestElement(int[] nums, int k){
        if(k > nums.length){
            return -1;
        }
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for(int i = 0; i < nums.length; i++){
            if(pq.size() < k){
                pq.add(nums[i]);
            }else{
                if(pq.peek() < nums[i]){
                    pq.poll();
                    pq.add(nums[i]);
                }
            }
        }
        int ans = pq.poll();
        return ans;
    }
    static void main(String[] args) {
        int[] nums = {1, 3, 9, 6, 87, 678, 457, 9889, 123345, 4567, 67878, 23567, 986443, 132567, 5788};
        int k = 6;
        int ans = KthLargestElement(nums, k);
        System.out.print("The "+k+"th largest element is "+ans);
    }
}
