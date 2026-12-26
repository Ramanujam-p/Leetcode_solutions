class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Map<Integer,Integer> m = new HashMap<>();
        Set<Integer> a = new HashSet<>();
        for(int i=0;i<bulbs.size();i++)
            m.put(bulbs.get(i),m.getOrDefault(bulbs.get(i),0)+1);
        for(int i=0;i<bulbs.size();i++)
            if(m.get(bulbs.get(i))%2!=0)
                a.add(bulbs.get(i));
        List<Integer> l = new ArrayList<>(a);
        Collections.sort(l);
        return l;
    }
}