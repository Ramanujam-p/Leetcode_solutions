class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        while(t>0)
        {
            if(x==100) break;
            if(x<70)
            {
                t-=fastRate;
                if(t>=0)
                    x++;
                else break;
            }
            else{
                t-=slowRate;
                if(t>=0)
                    x++;
                else break;
            }
        }
        
        return x;
    }
}