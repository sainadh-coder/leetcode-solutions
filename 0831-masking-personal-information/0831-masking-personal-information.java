class Solution {
    public String maskPII(String s) {
        if(s.contains("@")) {
            s = s.toLowerCase();
            int at = s.indexOf('@');
            String p = "";
            p += s.charAt(0);
            p += "*****";
            p += s.charAt(at - 1);
            p += s.substring(at);
            return p;
        }
        else {
            String p = "";
            for(int i = 0; i < s.length(); i++) {
                if(Character.isDigit(s.charAt(i))) {
                    p += s.charAt(i);
                }
            }
            int n = p.length();
            String last4 = p.substring(n - 4);
            int country = n - 10;
            if(country == 0) {
                return "***-***-" + last4;
            }
            else {
                String stars = "*".repeat(country);
                return "+" + stars + "-***-***-" + last4;
            }
        }
    }
}