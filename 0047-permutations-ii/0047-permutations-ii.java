class Solution {
    private static void b(List<Integer> c,List<List<Integer>> r,int[] nums,boolean[] u)
    {
        if(c.size()==nums.length)
        {
            r.add(new ArrayList<>(c));
            return;
        }
        for(int i=0;i<nums.length;i++)
        {
            if(u[i])    continue;
            if(i>0 && nums[i]==nums[i-1]&&!u[i-1] )   continue;
            u[i]=true;
            c.add(nums[i]);
            b(c,r,nums,u);
            c.remove(c.size()-1);
            u[i]=false;
        }
    }
    public List<List<Integer>> permuteUnique(int[] nums) {
        Arrays.sort(nums);
        List<Integer> c = new ArrayList<>();
        List<List<Integer>> r = new ArrayList<>();
        boolean[] u=new boolean[nums.length];
        b(c,r,nums,u);
        return r;
    }
}