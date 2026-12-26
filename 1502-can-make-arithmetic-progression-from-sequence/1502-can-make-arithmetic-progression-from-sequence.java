class Solution {
    public boolean canMakeArithmeticProgression(int[] arr) {
        Arrays.sort(arr);
        int n=arr.length;
        int s=arr[1]-arr[0];
        if(n>2)
        {
            for(int i=2;i<n;i++)
                if(arr[i]-arr[i-1]!=s)
                    return false;
        }
        return true;
    }
}