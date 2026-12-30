class Solution {
    public String[] uncommonFromSentences(String s1, String s2) {
        Map<String,Integer> m1 = new HashMap<>();
        Map<String,Integer> m2 = new HashMap<>();
        List<String> l = new ArrayList<>();
        String [] x = s1.split(" ");
        String [] y = s2.split(" ");
        for(String b:x)
            m1.put(b,m1.getOrDefault(b,0)+1);
        for(String c:y)
            m2.put(c,m2.getOrDefault(c,0)+1);
        
        for(String d:x)
            if(m1.get(d)==1)
            {
                if(m2.get(d)==null)
                    l.add(d);
            }
        for(String e:y)
            if(m2.get(e)==1)
            {
                if(m1.get(e)==null)
                    l.add(e);
            }
        return l.toArray(new String[0]);
    }
}