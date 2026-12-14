class Solution {
    //Brute Force: Generate all substrings and if duplicate break and check next substr
    public int lengthOfLongestSubstring(String s) 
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
}
