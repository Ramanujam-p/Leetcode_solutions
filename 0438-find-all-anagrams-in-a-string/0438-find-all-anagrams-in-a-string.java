class Solution {
    public boolean check(String a,String b)
    {
        int x=a.length(),y=b.length();
        if(x!=y) return false;
        int[] m = new int[26];
        for(int i=0;i<x;i++)
        {
            m[a.charAt(i)-'a']++;
            m[b.charAt(i)-'a']--;
        }
        for(int o:m)
            if(o!=0)
                return false;
        return true;
    }
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> l = new ArrayList<>();
        int n=s.length();
        int a=p.length();
        for(int i=0;i+a<=n;i++)
        {
            String b=s.substring(i,i+a);
            if(check(b,p))
                l.add(i);
        }
        return l;
    }
}