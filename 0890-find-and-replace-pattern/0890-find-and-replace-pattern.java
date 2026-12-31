class Solution {
    private boolean matches(String a,String pattern)
    {
        int n=a.length();
        int[] x = new int[26];
        int[] y = new int[26];
        for(int i=0;i<n;i++)
        {
            if(x[a.charAt(i)-'a']!=y[pattern.charAt(i)-'a']) return false;
            x[a.charAt(i)-'a']=i+1;
            y[pattern.charAt(i)-'a']=i+1;
        }
        return true;
    }
    public List<String> findAndReplacePattern(String[] words, String pattern) {
        List<String> l = new ArrayList<>();
        for(String a:words)
            if(matches(a,pattern))
                l.add(a);
        return l;
    }
}