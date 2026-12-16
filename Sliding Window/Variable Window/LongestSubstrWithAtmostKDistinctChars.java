
import java.util.*;
public class Solution {
	//CHECKOUT: FRUITS IN A BASKET - SIMILAR PROBLEM
	//Brute Force:
	//			Generate all substrings
	//			Using Set for each substring
	//			Add the element to set
	//			if(set.size()>k) - break
	//			keep updating maxLen
	public static int kDistinctChars1(int k, String s) 
	{
		// Write your code here
		int maxLen = 0;
		int n = s.length();
		for(int i=0;i<n;i++)
		{
			Set<Character> set = new HashSet<>();
			for(int j=i;j<n;j++)
			{
				char ch = s.charAt(j);

				set.add(ch);

				if(set.size()>k)
				break;

				maxLen = Math.max(maxLen,j-i+1);
			}
		}
		return maxLen;
	}
	//Optimal :
	//			Using sliding window
	public static int kDistinctChars(int k, String s) 
	{
		int maxLen = 0, n = s.length();
		int l=0,r=0;
		Map<Character,Integer> map = new HashMap<>();//char and last pos index
		while(r<n)
		{
			map.put(s.charAt(r),r);
			//shrink
			if(map.size()>k)
			{
				if(map.get(s.charAt(l))==l)
				{
					map.remove(s.charAt(l));
				}
				l++;
			}
			maxLen = Math.max(maxLen,r-l+1);
			r++;
		}
		return maxLen;
	}

}
