class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> a = new HashSet<>();
        for(int b:nums)
            a.add(b);
        int l=0;
        for(int c:a)
        {
            if(!a.contains(c-1))
            {
                int start=c,count=1;
                while(a.contains(start+1))
                {
                    start++;
                    count++;
                }
                l=Math.max(l,count);
            }
        }
        return l;
    }
}