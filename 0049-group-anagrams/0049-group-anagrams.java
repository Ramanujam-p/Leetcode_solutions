class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> m = new HashMap<>();
        for(String a:strs)
        {
            char[] b = a.toCharArray();
            Arrays.sort(b);
            String key = new String(b);
            m.putIfAbsent(key,new ArrayList<>());
            m.get(key).add(a);
        }
        return new ArrayList<>(m.values());
    }
}