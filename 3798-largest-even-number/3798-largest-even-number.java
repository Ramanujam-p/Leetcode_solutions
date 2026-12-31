class Solution {
    public String largestEven(String s) {
        int n = s.length();
        String res="";
        if(s.charAt(n-1)=='2') return s;
        int p=-1;
        for(int i=n-1;i>=0;i--)
        {
            if(s.charAt(i)=='1') continue;
            else
            {
                p=i;
                break;
            }
        }
        for(int i=0;i<=p && p!=-1;i++)
            res+=s.charAt(i);
        return res;
    }
}