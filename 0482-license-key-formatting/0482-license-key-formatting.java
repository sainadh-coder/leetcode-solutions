class Solution {
    public String licenseKeyFormatting(String s, int k) {
        String p = "";
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) != '-') {
                p += Character.toUpperCase(s.charAt(i));
            }
        }
        int first = p.length() % k;
        String ans = "";
        for (int i = 0; i < p.length(); i++) {
            if (i == first && first != 0) {
                ans += "-";
            }
            else if (i > first && (i - first) % k == 0) {
                ans += "-";
            }
            ans += p.charAt(i);
        }
        return ans;
    }
}