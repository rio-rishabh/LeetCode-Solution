package CompanyPrep.Amazon;

import java.util.HashMap;
import java.util.PriorityQueue;
public class TopKFrequentElements {
    public static void main(String args[]){
        int nums[] = {1,1,1,2,2,3};
        int k = 2;
        System.out.println(topKFrequent(nums, k));
    }
    public static int[] topKFrequent(int[] nums, int k) { 
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int num : nums){
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> map.get(b) - map.get(a));
        for(int num : map.keySet()){
            pq.add(num);
        }
        int[] result = new int[k];
        for(int i = 0; i < k; i++){
            result[i] = pq.poll();
        }
        return result;
    }
}

/*
 * Time Complexity: O(n log n)
 *   Count frequencies in O(n), then heapify/poll unique values in O(m log m), m <= n.
 * Space Complexity: O(n)
 */




