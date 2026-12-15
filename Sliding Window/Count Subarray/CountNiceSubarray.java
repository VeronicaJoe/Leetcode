class Solution {
    //Brute Force: Generate all subarray
    //             In a subarray having k odd nos -> cnt++
    public int numberOfSubarrays1(int[] nums, int k) 
    {
        int cnt = 0,n = nums.length;
        for(int i=0;i<n;i++)
        {
            int oddCnt = 0;
            for(int j=i;j<n;j++)
            {
                if(nums[j]%2!=0)
                oddCnt++;
                if(oddCnt>k)
                break;

                if(oddCnt==k)
                cnt++;
            }
        }
        return cnt;
    }
    //Optimal: Sliding Window
    //         Exactly k off numbers asked -> Exactly(k) = atmost(k)-atmost(k-1)
    public int numberOfSubarrays(int[] nums, int k) 
    {
        return atmost(nums,k)-atmost(nums,k-1);
    }
    private int atmost(int[] nums,int k)
    {
        if(k<0)
        return 0;

        int cnt = 0,n = nums.length;
        int left = 0, right = 0, oddCnt = 0;
        while(right<n)
        {
            //condition
            if(nums[right]%2!=0)
            oddCnt++;
            //shrink
            while(oddCnt>k)
            {
                //Missed out that only decrement oddCnt if it is a odd number 
                if(nums[left]%2!=0)
                    oddCnt--;
                left++;
            }
            //condition met
            if(oddCnt<=k)
            cnt+=(right-left+1);
            //expand
            right++;
        }
        return cnt;
    }
}
