class Solution {
    public int f(int i)
    {
        int c=0;
        while(i!=0)
        {
            i&=(i-1);
            c++;
        }
        return c;
    }
    public int[] countBits(int n) {
        int[] a = new int[n+1];
        for(int i=0;i<=n;i++)
            a[i]=f(i);
        return a;
    }
}