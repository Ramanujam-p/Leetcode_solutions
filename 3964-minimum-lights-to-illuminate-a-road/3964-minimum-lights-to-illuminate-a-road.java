class Solution {
    public int minLights(int[] lights) {
        int c=0,n=lights.length,d=0;
        boolean[] a = new boolean[n];
        int[] b = new int[n+1];
        for(int i=0;i<n;i++)
        {
            int v=lights[i];
            if(v==0) continue;
            int l=Math.max(0,i-v);
            int r=Math.min(n-1,i+v);
            b[l]++;
            b[r+1]--;
        }
        for(int i=0;i<n;i++)
        {
            d+=b[i];
            a[i]=d>0;
        }
        for(int i=0;i<n;i++)
        {
            if(!a[i])
            {
                c++;
                i+=2;
            }
        }
        return c;
    }
}