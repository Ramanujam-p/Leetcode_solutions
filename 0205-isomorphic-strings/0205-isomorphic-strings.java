class Solution {
    public boolean isIsomorphic(String s, String t) {
        int n=s.length();
        String res1="",res2="";
        Map<Character,Character> m1 = new HashMap<>();
        Map<Character,Character> m2 = new HashMap<>();
        int i=0,j=0;
        while(i<n)
        {
            m1.put(s.charAt(i),t.charAt(j));
            m2.put(t.charAt(i),s.charAt(j));
            i++;
            j++;
        }
        for(char c:s.toCharArray())
            res1+=m1.get(c);
        for(char d:t.toCharArray())
            res2+=m2.get(d);
        return res1.equals(t) && res2.equals(s);
    }
}