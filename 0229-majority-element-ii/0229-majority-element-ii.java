class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int n=nums.length;
        List<Integer> l = new ArrayList<>();
        int c1=0,c2=0,ca1=0,ca2=0;
        for(int a:nums)
            {
                if(a==ca1) c1++;
                else if(a==ca2) c2++;
                else if(c1==0)
                { ca1=a;c1++;}
                else if(c2==0) {ca2=a;
                                c2++;}
                else{
                    c1--;
                    c2--;
                }
            }
        c1=0;c2=0;
        for(int a:nums)
            {
                if(ca1==a) c1++;
                else if(ca2==a) c2++;
            }
        if(c1>(n/3)) l.add(ca1);
        if(c2>(n/3)) l.add(ca2);
        return l;
    }
}