class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = words.length,k=0;
        String res="";
        for(String a:words)
        {
                res+=a;
                if(res.equals(s)) return true;
        }
        return false;
    }
}