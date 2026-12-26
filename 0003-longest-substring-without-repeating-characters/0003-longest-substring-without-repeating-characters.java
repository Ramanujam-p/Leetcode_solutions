class Solution {
    public int lengthOfLongestSubstring(String s) {
        int l=0,r=0,m=0;
        Map<Character,Integer> a=new HashMap<>();
        for(r=0;r<s.length();r++)
        {
            char c=s.charAt(r);
            if(a.containsKey(c))
                l=Math.max(l,a.get(c)+1);
            a.put(c,r);
            m=Math.max(m,r-l+1);
        }
        return m;
    }
}