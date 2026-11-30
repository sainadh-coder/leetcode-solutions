class Solution {
    public int repeatedStringMatch(String a, String b) {
        int count = 0;
        String p = "";
        while(p.length() < b.length()) {
            p += a;
            count++;
        }
        if(p.contains(b)) {
            return count;
        }
        p += a;
        count++;
        if(p.contains(b)) {
            return count;
        }
        return -1;
    }
}