class Solution {
    public int firstMissingPositive(int[] nums) {
        Set<Integer> a = new HashSet<>();
        int n = nums.length;
        for(int i=0;i<n;i++)
            a.add(nums[i]);
        for(int i=1;i<=n+1;i++)
            if(!a.contains(i))
                return i;
        return -1;
    }
}