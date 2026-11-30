class Solution {
    public int maxRepeating(String sequence, String word) {
        int k = 0;
        StringBuilder current = new StringBuilder(word);
        while (sequence.contains(current.toString())) {
            k++;
            current.append(word);
        }
        return k;
    }
}