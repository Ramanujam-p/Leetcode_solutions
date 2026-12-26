class Solution {
    public int f(int i)
    {
        int t=0;
        while(i!=0)
        {
            i&=(i-1);
            t++;
        }
        return t;
    }
    public int sumIndicesWithKSetBits(List<Integer> nums, int k) {
        int n=nums.size(),a=0;
        for(int i=0;i<n;i++)
        {
            int c=f(i);
            if(c==k)    a+=nums.get(i);
        }
        return a;
    }
}