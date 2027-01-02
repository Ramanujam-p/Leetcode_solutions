class Solution {
    public String removeDigit(String number, char digit) {
        int n=number.length();
        List<Integer> a = new ArrayList<>();
        for(int i=0;i<n;i++)
            if(number.charAt(i)==digit)
                a.add(i);
        String res="";
        for(int b:a)
        {
            String num="";
            for(int j=0;j<number.length();j++)
            {
                if(b==j) continue;
                num+=number.charAt(j);
            }
            if(res.equals("") || num.compareTo(res)>0)
                res=num;
        }
        return res;
    }
}