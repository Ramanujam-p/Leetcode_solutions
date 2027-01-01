class Solution {
    public int firstMatchingIndex(String s) {
        int n=s.length();
        int l=0,r=n-1,i=0;
        while(l<=r)
        {
            if(s.charAt(l)==s.charAt(n-1-i))    return l;
            l++;r--;i++;
        }
        return -1;
    }
}