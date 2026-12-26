class Solution {
    public int findKOr(int[] nums, int k) {
        int s=0;
        for(int i=0;i<32;i++)
        {
            int c=0;
            for(int a:nums)
                if((a&(1<<i))!=0)
                    c++;
            if(c>=k)    s+=Math.pow(2,i);
        }
        return s;
    }
}