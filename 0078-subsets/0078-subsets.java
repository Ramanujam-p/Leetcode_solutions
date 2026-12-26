class Solution {
    public void b(int i,int[] nums,List<List<Integer>> r,List<Integer> c)
    {
        //Base Case
        if(i==nums.length)
        {
            r.add(new ArrayList<>(c));
            return;
        }
        //Choose
        c.add(nums[i]);
        //Explore
        b(i+1,nums,r,c);
        //Undo
        c.remove(c.size()-1);
        //skip
        b(i+1,nums,r,c);
    }
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> r = new ArrayList<>();
        List<Integer> c = new ArrayList<>();
        b(0,nums,r,c);
        return r;
    }
}