class Solution {
    public String replaceDigits(String s) {
        StringBuilder res=new StringBuilder();
        int n=s.length();
        char p=' ';
        for(int i=0;i<n;i++)
        {
            if(i>0) p=s.charAt(i-1);
            char a = s.charAt(i);
            if(Character.isLetter(a))
                res.append(a);
            else
            {
                char b=(char)(p+(a-'0'));
                res.append(b);
            }
        }
        return res.toString();
    }
}