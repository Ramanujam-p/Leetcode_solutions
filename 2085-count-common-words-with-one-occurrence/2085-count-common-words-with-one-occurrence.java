class Solution {
    public int countWords(String[] words1, String[] words2) {
        Map<String,Integer> m = new HashMap<>();
        Map<String,Integer> n = new HashMap<>();
        for(String a:words1)
            m.put(a,m.getOrDefault(a,0)+1);
        for(String b:words2)
            n.put(b,n.getOrDefault(b,0)+1);
        int c=0;
        for(String a:words1)
            if(m.get(a)==1)
            {
                if(n.get(a)==null)  continue;
                else if(n.get(a)==1) c++;
            }          
        return c;
    }
}