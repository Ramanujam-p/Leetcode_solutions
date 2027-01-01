class Solution {
    private int gcd(int a,int b)
    {
        while(b!=0)
        {
            int t=a%b; 
            a=b;
            b=t;
        }
        return a;
    }
    private int findFirstDigit(int n)
    {
        int res=0;
        if(n<10) return n;
        while(n>=10)
        {
            n/=10;
            res=n;
        }
        return res;
    }
    private int findLastDigit(int n)
    {
        if(n<10) return n;
        return n%10;
    }
    public int countBeautifulPairs(int[] nums) {
        int n=nums.length,c=0;
        for(int i=0;i<n;i++)
        {
            for(int j=i+1;j<n;j++)
            {
                int a=nums[i];
                int b=nums[j];
                int firstDigit=findFirstDigit(a);
                int lastDigit=findLastDigit(b);
                if(gcd(firstDigit,lastDigit)==1)
                    c++;
            }
        }
        return c;
    }
}