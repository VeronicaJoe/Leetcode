class Solution {
    //subarray
    //avg
    //max avg
    //Brute Force: Generate all subarrays
    public double findMaxAverage1(int[] nums, int k) {
        int len = nums.length;
        double maxAvg = Double.NEGATIVE_INFINITY;
        for (int i = 0; i < len; i++) {
            int sum = 0;
            for (int j = i; j < len; j++) {
                if (j - i + 1 > k) {
                    break;
                }
                sum += nums[j];

                if (j - i + 1 == k) {
                    double avg = (double) sum / k;
                    maxAvg = Math.max(maxAvg, avg);
                }
            }
        }
        return maxAvg;
    }
    //Optimal: Using sliding window
    public double findMaxAverage(int[] nums, int k) 
    {
        //find max sum -> take the avg at the end
        if(k>nums.length)
        return 0;
        //1.compute sum from 0->k-1
        int sum = 0;
        for(int i=0;i<k;i++)
        {
            sum+=nums[i];
        }
        //2.slide window
        int maxSum = sum;
        int left = 1,right=k;
        while(right<nums.length)
        {
            sum-=nums[left-1];//shrink
            sum+=nums[right];//expand
            maxSum = Math.max(sum,maxSum);
            left++;
            right++;
        }
        return (double)maxSum/k;
    }

}
