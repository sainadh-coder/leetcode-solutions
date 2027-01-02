import java.util.Arrays;

class Solution {
    public int secondHighest(String s) {
        // 1. Convert string to char array and sort it
        char[] chars = s.toCharArray();
        Arrays.sort(chars);
        
        int largest = -1;
        
        // 2. Traverse from the end (largest characters first)
        for (int i = chars.length - 1; i >= 0; i--) {
            if (Character.isDigit(chars[i])) {
                int digit = chars[i] - '0';
                
                if (largest == -1) {
                    largest = digit; // First digit seen is the largest
                } else if (digit != largest) {
                    return digit;    // First distinct smaller digit is the second largest
                }
            }
        }
        
        return -1; // Fewer than 2 distinct digits found
    }
}