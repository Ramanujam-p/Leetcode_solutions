class Solution {
    public boolean repeatedSubstringPattern(String s) {
        String d=s+s;
        String e=d.substring(1,d.length()-1);
        return e.contains(s);
    }
}