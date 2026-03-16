package byweekly.test4;

import java.util.*;

public class KthLargest_Element {
    int solve(ArrayList<Integer> nums , int k){
    PriorityQueue <Integer> pq = new PriorityQueue<>();

    for(int n:nums){
        pq.add(n);

        if(pq.size()>k){
            pq.poll();
        }
    }
    return pq.peek();
    }

    public static void main(String[] args) {
        int[] num= {3,2,1,5,6,4};
        int k=2;
        ArrayList<Integer> list= new ArrayList<>();
        for(int n:num){
            list.add(n);
        }
        KthLargest_Element obj = new KthLargest_Element();
        int result = obj.solve(list, k);
        System.out.println(result);
    }
}
