class Solution {
    //Brute Force: Generate all subarrays
    //             Count zeroes
    //             If zeroCnt>k -> break
    //             else update the maxLen
    public int longestOnes1(int[] nums, int k)
    {
        int maxLen = 0;
        int n = nums.length;
        for(int i=0;i<n;i++)
        {
            int zeroCnt = 0;
            for(int j=i;j<n;j++)
            {
                if(nums[j]==0)
                zeroCnt++;

                 if(zeroCnt>k)
                break;

                maxLen = Math.max(maxLen,j-i+1);
            }
        }
        return maxLen;
    }
    //Optimal : Using Sliding Window
    public int longestOnes(int[] nums,int k)
    {
        int maxLen = 0;
        int l = 0,r =0;
        int zeroCnt = 0;
        while(r<nums.length)
        {
            if(nums[r]==0)
            zeroCnt++;

            //shrink
            while(zeroCnt>k)
            {
                if(nums[l]==0)
                zeroCnt--;
                l++;
            }

            maxLen = Math.max(maxLen,r-l+1);
            //expand
            r++;
        }
        return maxLen;
    }
}
