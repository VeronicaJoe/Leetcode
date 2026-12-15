class Solution {
    //Brute Force: Generate all subarrays 
    //             Size k
    //             Avg >= Threshold
    public int numOfSubarrays1(int[] arr, int k, int threshold) 
    {
        int len = arr.length;
        int cnt = 0;
        for(int i=0;i<len;i++)
        {
            int sum = 0;
            for(int j=i;j<len;j++)
            {
                if(j-i+1>k)
                break;

                sum+=arr[j];
                if(j-i+1==k)
                {
                    int avg = sum/k;
                    if(avg>=threshold)
                    cnt++;
                }
            }
        }
        return cnt;
    }

    //Optimal: Using Sliding Window
    public int numOfSubarrays(int[] arr,int k,int threshold)
    {
        int n = arr.length;
        int sum = 0,cnt = 0;
        for(int i=0;i<k;i++)
        {
            sum+=arr[i];
        }
        int avg = sum/k;
        if(avg>=threshold)
        cnt++;

        int left = 0, right = k;
        while(right<n)
        {
            if(right-left+1>k)
            {
                sum-=arr[left];
                left++;
            }
            sum+=arr[right];
            if(right-left+1==k&&sum>=k*threshold)
            cnt++;
            right++;
        }
        return cnt;
    }
}
