class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] a = new int[100];
        List<Integer> l = new ArrayList<>();
        for(int x:bulbs)
            a[x-1]++;
        for(int i=0;i<100;i++)
            if(a[i]%2!=0)
                l.add(i+1);
        return l;
    }
}