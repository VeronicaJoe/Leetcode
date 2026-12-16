class Solution {
    //Longest subarray with atmost 2 dintinct elements
    //Brute Force:
    //           Generate all subarrays
    //           Use a hashSet for every subarray
    //           If hashset<=2 - update maxLen
    //           else break
    public int totalFruit1(int[] fruits) 
    {    
        int n = fruits.length;
        int maxLen = 0;
        for(int i=0;i<n;i++)
        {
            Set<Integer> set = new HashSet<>();
            for(int j=i;j<n;j++)
            {
                set.add(fruits[j]);
                if(set.size()>2)
                break;

                maxLen = Math.max(maxLen,j-i+1);
            }
        }
        return maxLen;
    }
    //Optimal Approach:
    //                  Using a Sliding Window
    //                  Use a hashmap have only 2 keys and store the freq of the keys
    //                  Why map instead of set if we shrink and remove from left and if suppose that same element is present further in the subarray then we wrongly removed the element - so use a hashmap
    public int totalFruit2(int[] fruits) 
    {
        int n = fruits.length;
        int maxLen = 0;
        int left = 0,right = 0;
        Map<Integer,Integer> map = new HashMap<>();
        while(right<n)
        {
            map.put(fruits[right],map.getOrDefault(fruits[right],0)+1);
            //shrink
            while(map.size()>2)
            {
                map.put(fruits[left],map.get(fruits[left])-1);
                if(map.get(fruits[left])==0)
                {
                    map.remove(fruits[left]);
                }
                left++;
            }
            //update maxLen
            maxLen = Math.max(maxLen,right-left+1);
            //expand
            right++;
        }
        return maxLen;
    }
    //TC: O(N+N) SC:O(N)
    //Much More Optimal Approach
    //                          Using Map -> fruitType mapped to last index position of the element
    public int totalFruit(int[] fruits) 
    {
        int n = fruits.length;
        int maxLen = 0;
        int l = 0,r = 0;
        Map<Integer,Integer> map = new HashMap<>();
        while(r<n)
        {
            map.put(fruits[r],r);//last index we keep updating
            //shrink
            if(map.size()>2)
            {
                if(map.get(fruits[l])==l)//it means fruitType is already in the lastIndex so remove
                {
                    map.remove(fruits[l]);
                }
                l++;
            }
            maxLen = Math.max(maxLen,r-l+1);
            r++;
        }
        return maxLen;
    }
    //TC:O(N) SC:O(1)
}
