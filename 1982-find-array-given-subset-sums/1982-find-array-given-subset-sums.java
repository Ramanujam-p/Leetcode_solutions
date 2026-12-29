class Solution {
    private void f(List<Integer> ans,int n,int[] nums)
    {
        if(n==0) return;
        int d=nums[1]-nums[0];
        TreeMap<Integer,Integer> m = new TreeMap<>();
        for(int z:nums)
            m.put(z,m.getOrDefault(z,0)+1);
        List<Integer> withoutX=new ArrayList<>();
        List<Integer> withX=new ArrayList<>();
        while(!m.isEmpty())
        {
            int a=m.firstKey();
            int b=a+d;
            m.put(a,m.get(a)-1);
            if(m.get(a)==0) m.remove(a);
            int c=m.get(b);
            if(c==1) m.remove(b);
            else m.put(b,c-1);
            withoutX.add(a);
            withX.add(b);
        }
        if(withoutX.contains(0))
        {
            ans.add(d);
            f(ans,n-1,withoutX.stream().mapToInt(Integer::intValue).toArray());
        }
        else
        {
            ans.add(-d);
            f(ans,n-1,withX.stream().mapToInt(Integer::intValue).toArray());
        }
    }
    public int[] recoverArray(int n, int[] sums) {
        Arrays.sort(sums);
        List<Integer> a = new ArrayList<>();
        f(a,n,sums);
        int[] r = new int[n];
        for(int i=0;i<n;i++)
            r[i]=a.get(i);
        return r;
    }
}