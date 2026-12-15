class Solution {
    public String replaceDigits(String s) {
        int n = s.length();
        char[] charA = s.toCharArray();
        
        for (int i = 1; i < n; i += 2) {
            charA[i] = (char) (charA[i - 1] + (charA[i] - '0'));
        }
        
        return new String(charA);
    }
}
