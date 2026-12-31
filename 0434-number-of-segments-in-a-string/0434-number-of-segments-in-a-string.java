class Solution {
    public int countSegments(String s) {
        if(s.isEmpty()) return 0;
        String a = s.trim();
        if(a.isEmpty()) return 0;
        return a.split("\\s+").length;
    }
}