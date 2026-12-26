class Solution {
    public int singleNumber(int[] nums) {
        //0010
        //0010
        //0011
        //0010
        int a=0;
        for(int i=0;i<32;i++)
        {
            int c=0;
            for(int n:nums)
                if((n & (1<<i))!=0)
                    c++;
            if(c%3!=0)
                a|=1<<i;
        }
        return a;
    }
}