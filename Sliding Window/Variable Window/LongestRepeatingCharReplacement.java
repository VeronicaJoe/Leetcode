class Solution {
    //Brute Force: Generate all substrings
    //             For each substring -> freq calc
    //             Get the maxFreq from the substring
    //             if(windowLen-maxFreq<=k) - update maxLen
    //             else break;
    public int characterReplacement1(String s, int k)
    {
        int maxLen = 0;
        int n = s.length();
        for(int i=0;i<n;i++)
        {
            int[] freq = new int[26];
            int maxFreq = Integer.MIN_VALUE;
            for(int j=i;j<n;j++)
            {
                char ch = s.charAt(j);
                freq[ch-'A']++;
                maxFreq = Math.max(maxFreq,freq[ch-'A']);
                int windowLen = j-i+1;
                //invalid
                if(windowLen-maxFreq>k)
                break;

                maxLen = Math.max(maxLen,windowLen);
            }
        }
        return maxLen;
    }
    //Optimal: Using Sliding Window
    public int characterReplacement(String s, int k)
    {
        int l = 0,r = 0;
        int n = s.length();
        int[] freq = new int[26];
        int maxFreq = Integer.MIN_VALUE;
        int maxLen = 0;

        while(r<n)
        {
            freq[s.charAt(r)-'A']++;
            maxFreq = Math.max(maxFreq,freq[s.charAt(r)-'A']);
            //shrink
            while((r-l+1)-maxFreq>k)
            {
                freq[s.charAt(l)-'A']--;
                l++;
            }
            maxLen = Math.max(maxLen,r-l+1);
            //expand
            r++;
        }
        return maxLen;
    }
}
