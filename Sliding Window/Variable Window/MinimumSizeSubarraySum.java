class Solution {
    //Brute Force:
    //           Generate all Subarray
    //           Min length subarray
    //           sum>=target
    public int minSubArrayLen1(int target, int[] nums) 
    {
        int minLen = Integer.MAX_VALUE, n = nums.length;
        for(int i = 0;i<n;i++)
        {
            int sum = 0;
            for(int j=i;j<n;j++)
            {
                sum+=nums[j];
                if(sum>=target)
                {
                    minLen = Math.min(minLen,j-i+1);
                    break;
                }
            }
        }    
        return (minLen==Integer.MAX_VALUE)?0:minLen;
    }
    //Optimal:
    //       Using Sliding Window - Variable
    //       We continue shrinking the window as long as sum >= target because we want to find the smallest possible valid subarray.
    public int minSubArrayLen(int target, int[] nums) 
    {
        int n = nums.length, left = 0, right = 0;
        int sum = 0, minLen = Integer.MAX_VALUE;
        while(right<n)
        {
            sum+=nums[right];
            while(sum>=target)
            {
                minLen = Math.min(minLen,right-left+1);
                sum-=nums[left];
                left++;
            }
            right++;            
        }
        return (minLen==Integer.MAX_VALUE)?0:minLen;
    }
}
