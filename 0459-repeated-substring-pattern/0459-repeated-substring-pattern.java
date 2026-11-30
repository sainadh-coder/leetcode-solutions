class Solution {
    public boolean repeatedSubstringPattern(String s) {
        String p = s + s;
        return p.substring(1, p.length()-1).contains(s);
    }
}