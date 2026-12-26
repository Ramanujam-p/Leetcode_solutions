class Solution {
    public int[] singleNumber(int[] nums) {
        int r=0;
        for(int a:nums)
            r^=a;
        int m = r & (-r);
        int a=0,b=0;
        for(int d:nums)
            {
                if((m&d)!=0)
                    a^=d;
                else 
                    b^=d;
            }
        return new int[] {a,b};
    }
}