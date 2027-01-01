/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int l=1,h=n;//l=1 h=5
        while(l<h)//1<5
        {
            int m=l+(h-l)/2; //m=3,l=4
            if(isBadVersion(m)) h=m;//h=4
            else
            l=m+1;//l=4
        }
        return l;
    }
}