class Solution {
    //Brute Force: Generate all substrings and if duplicate break and check next substr
    public int lengthOfLongestSubstring1(String s) 
    {
        int maxLen = 0;
        int len = s.length();
        for(int i =0;i<len;i++)
        {
            Set<Character> set = new HashSet<>();
            for(int j=i;j<len;j++)
            {
                char ch = s.charAt(j);
                if(set.contains(ch))
                {
                    break;
                }
                set.add(ch);
                maxLen = Math.max(maxLen,j-i+1);
            }
        }    
        return maxLen;
    }
    //TC: O(N^2) SC:O(N)
    //Optimal Approach: Using 2 ptr+Sliding Window
    //"pwwkew"
    public int lengthOfLongestSubstring(String s) 
    {
        int maxLen = 0;
        int left = 0,right = 0,n=s.length();
        Set<Character> set = new HashSet<>();
        while(right<n)
        {
            char ch = s.charAt(right);
            //shrink
            //We keep shrinking the window until the previous occurrence of the duplicate character is removed from the Set.
            while(set.contains(ch))
            {
                set.remove(s.charAt(left));
                left++;
            }
            set.add(ch);
            maxLen = Math.max(maxLen,right-left+1);
            //expand
            right++;
        }
        return maxLen;
    }
    //TC: O(N+N) SC:O(N)
}
