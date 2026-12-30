class Solution {
    //Better Approach: Using Max Heap
    public int findKthLargest1(int[] nums, int k) 
    {
        //1. Add all the nums values to the queue
        PriorityQueue<Integer> pq = new PriorityQueue<>((a,b)->Integer.compare(b,a));  //Max Heap
        for(int num:nums)
        {
            pq.offer(num);
        }
        
        //2. remove the k - 1 largest, so the kth largest is on top
        while(k>1)
        {
            pq.poll();//6 
            k--;//1 
        }
        
        return pq.poll();
    }
    //TC: n log n + k log n
    //SC: O(n)
    //Optimal Approach: Using Min Heap
    public int findKthLargest(int[] nums, int k) 
    {
        //1. Min Heap: size - k
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for(int num:nums)
        {
            pq.offer(num);
            //If the size exceeds the k - poll out the min
            if(pq.size()>k)
            {
                pq.poll();
            }
        }
        //the top of pq will have the kth largest value
        return pq.poll();
    }
    //TC: O(n log k) - n=no of insertions ,k=size of pq
    //SC: O(k)
}
