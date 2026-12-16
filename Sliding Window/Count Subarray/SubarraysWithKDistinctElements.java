class Solution {
    //Brute Force: 
    //          Generate all subarrays
    //          Use a hashset
    //          If set.size()>k break
    //          keep updating cnt
    public int subarraysWithKDistinct1(int[] nums, int k) 
    {
        int cnt = 0;
        int n = nums.length;
        for(int i=0;i<n;i++)
        {
            Set<Integer> set = new HashSet<>();
            for(int j=i;j<n;j++)
            {
                set.add(nums[j]);
                if(set.size()>k)
                break;
                if(set.size()==k)
                cnt++;
            }
        }
        return cnt;
    }
    //Optimal: Using Sliding Window
    //          Count subarrays exact(k) = atmost(k)-atmost(k-1)
    public int subarraysWithKDistinct(int[] nums, int k) 
    {
        return atMost(nums,k)-atMost(nums,k-1);
    }
    private int atMost(int[] nums,int k)
    {
        if(k<=0)
        return 0;
        int cnt = 0;
        int l = 0,r = 0;
        int n =nums.length;
        Map<Integer,Integer> map = new HashMap<>();//num and the last pos ind
        while(r<n)
        {
            map.put(nums[r],r);
            //shrink
            while(map.size()>k)
            {
                if(map.get(nums[l])==l)
                {
                    map.remove(nums[l]);
                }
                l++;
            }
            cnt+=(r-l+1);
            //expand;
            r++;
        }
        return cnt;
    }
}
