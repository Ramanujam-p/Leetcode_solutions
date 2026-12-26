class Solution {
    public int duplicateNumbersXOR(int[] nums) {
        int r=0;
        List<Integer> l = new ArrayList<>();
        Map<Integer,Integer> m = new HashMap<>();
        for(int a:nums)
            m.put(a,m.getOrDefault(a,0)+1);
        for(Map.Entry<Integer,Integer> n:m.entrySet())
            if(n.getValue()==2)
                l.add(n.getKey());
        if(l.size()<1) return r;
        for(int a:l)
            r^=a;
        return r;
    }
}