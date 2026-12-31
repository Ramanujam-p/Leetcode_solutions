class Solution {
    public boolean wordPattern(String pattern, String s) {
        String[] a = s.split(" ");
        Map<Character,String> m = new HashMap<>();
        int i=0,j=0;
        int n1=pattern.length(),n2=a.length;
        if(n1!=n2) return false;
        while(i<n1 && j<n2)
        {
            char c=pattern.charAt(i);
            if(!m.containsKey(c) && m.containsValue(a[j])) return false;
            m.put(pattern.charAt(i),a[j]);
            i++;j++;
        }
        String res="";
        for(char z:pattern.toCharArray())
        {
            res+=m.get(z);
            res+=" ";
        }
        String result=res.stripTrailing();
        return result.equals(s);
    }
}