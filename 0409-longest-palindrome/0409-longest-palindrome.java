class Solution {
    public int longestPalindrome(String s) {
        Map<Character,Integer> m = new HashMap<>();
        for(char c:s.toCharArray())
            m.put(c,m.getOrDefault(c,0)+1);
        int r=0;
        boolean f=false;
        for(int a:m.values())
        {
            if(a%2==0)
                r+=a;
            else
            {
                r+=a-1;
                f=true;
            }
        }
        if(f) return r+1;
        return r;
    }
}