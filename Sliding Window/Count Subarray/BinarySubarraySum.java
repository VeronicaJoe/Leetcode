class Solution {
    //Brute Force: Generate all subarrays
    //             Calculate the sum
    //             sum == goal -> increment till sum>goal
    
    public int numSubarraysWithSum1(int[] nums, int goal) 
    {
        int cnt = 0;
        int n = nums.length;
        for(int i=0;i<n;i++)
        {
            int sum = 0;
            for(int j=i;j<n;j++)
            {
                sum+=nums[j];
                if(sum>goal)
                break;

                if(sum==goal)
                {
                    cnt++;
                }
            }
        }
        return cnt;
    }

    //Optimal: Using Sliding Window
    //         No of subarrays sum==goal = (No of subarrays sum<=goal)-(No of subarrays sum<=goal-1)
    //          Eg: goal = 2 -> (0,1,2)-(0,1) => 2
    public int numSubarraysWithSum(int[] nums, int goal)
    {
        return atMostGoalSubarrays(nums,goal)-atMostGoalSubarrays(nums,goal-1);
    }
    private int atMostGoalSubarrays(int[] nums,int goal)
    {
        //Edge Case:
        if(goal<0)
        return 0;
        int cnt = 0;
        int left = 0,right = 0;
        int n = nums.length,sum = 0;
        while(right<n)
        {
            sum+=nums[right];
            //shrink
            while(sum>goal)
            {
                sum-=nums[left];
                left++;
            }
            if(sum<=goal)
            cnt+=(right-left+1);
            right++;
        }
        return cnt;
    }
}
