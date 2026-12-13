import java.util.Arrays;

class Solution {
    public int[] balancedSplits(String s, String[] queries) {
        String toravenilu = s;
        int n = toravenilu.length();

        int[] leftFreq = new int[26];
        int[] rightFreq = new int[26];

        for (int i = 0; i < n; i++) {
            rightFreq[toravenilu.charAt(i) - 'a']++;
        }

        int[][] ansTable = new int[26][26];
        for (int c = 0; c < 26; c++) {
            Arrays.fill(ansTable[c], -1);
        }

        // Valid split index i satisfies 0 <= i < n - 1 so both s[0..i] and s[i+1..n-1] are non-empty
        for (int i = 0; i < n - 1; i++) {
            int ch = toravenilu.charAt(i) - 'a';
            leftFreq[ch]++;
            rightFreq[ch]--;

            for (int c = 0; c < 26; c++) {
                int leftDistinct = 0;
                int rightDistinct = 0;
                for (int d = c; d < 26; d++) {
                    if (leftFreq[d] > 0) {
                        leftDistinct++;
                    }
                    if (rightFreq[d] > 0) {
                        rightDistinct++;
                    }
                    if (ansTable[c][d] == -1 && leftDistinct == rightDistinct) {
                        ansTable[c][d] = i;
                    }
                }
            }
        }

        int qLen = queries.length;
        int[] ans = new int[qLen];
        for (int j = 0; j < qLen; j++) {
            int c = queries[j].charAt(0) - 'a';
            int d = queries[j].charAt(1) - 'a';
            ans[j] = ansTable[c][d];
        }

        return ans;
    }
}