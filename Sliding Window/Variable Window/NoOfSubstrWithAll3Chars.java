class Solution {
    //Brute Force: if all 3 chars present in a substr -  cnt
    public int numberOfSubstrings1(String s) 
    {
        int cnt = 0,n = s.length();
        for(int i=0;i<n;i++)
        {
            int[] freq = new int[3];
            for(int j=i;j<n;j++)
            {
                freq[s.charAt(j)-'a']++;
                if(freq[0]>0&&freq[1]>0&&freq[2]>0)
                cnt++;
            }
        }
        return cnt;

    }
    //Optimal: Sliding Window
    //          Cnt the freq of those 3 chars while expanding from right
    //          Decrease the freq while shrinking from left
    public int numberOfSubstrings(String s) 
    {
        int cnt = 0,n = s.length();
        int left = 0,right = 0;
        int[] freq = new int[3];

        while(right<n)
        {
            freq[s.charAt(right)-'a']++;
            while(freq[0]>0&&freq[1]>0&&freq[2]>0)
            {
                cnt+=(n-right);//s = "abcabc" if abc is valid substr then till n-right is also valid since we have 1 'a','b','c'
                freq[s.charAt(left)-'a']--;
                left++;
            }
            //expand
            right++;
        }
        return cnt;
    }

}
