class Solution {
    public boolean detectCapitalUse(String word) {
        char[] c = word.toCharArray();
        boolean allCaps = true;
        boolean allSmall = true;
        boolean firstCaps = true;
        for (int i = 0; i < c.length; i++) {
            if (Character.isUpperCase(c[i])) {
                allSmall = false;
                if (i != 0) {
                    firstCaps = false;
                }
            } else {
                allCaps = false;
            }
        }
        return allCaps || allSmall || firstCaps;
    }
}