class Solution {
    //Brute Force: Generate all subarrays
    public long maximumSubarraySum1(int[] nums, int k) 
    {
        int n = nums.length;
        long maxSum = 0;
        for(int i=0;i<n;i++)
        {
            //set -> dintinct nums
            Set<Integer> set = new HashSet<>();
            long sum = 0;
            for(int j=i;j<n;j++)
            {
                if(set.contains(nums[j]))
                break;
                if(set.size()>k)
                break;
                set.add(nums[j]);
                sum+=nums[j];
                if(set.size()==k)
                {
                    maxSum = Math.max(maxSum,sum);
                }
            }
        }
        return maxSum;
    }
    //Optimal: Using Sliding Window - Fixed window
    public long maximumSubarraySum(int[] nums,int k)
    {
        int n = nums.length;
        long maxSum = 0;
        Set<Integer> set = new HashSet<>();
        long sum = 0;
        int left = 0,right=0;
        while(right<n)
        {
            //duplicate check
            while(set.contains(nums[right]))
            {
                set.remove(nums[left]);
                sum-=nums[left];
                left++;
            }
            set.add(nums[right]);
            sum+=nums[right];
            //remove invalid window values
            if(right-left+1>k)
            {
                set.remove(nums[left]);
                sum-=nums[left];
                left++;
            }
            //if window size reached -> k
            if(right-left+1==k)
            maxSum = Math.max(maxSum,sum);
            right++;
        }
        return maxSum;
    }
}
