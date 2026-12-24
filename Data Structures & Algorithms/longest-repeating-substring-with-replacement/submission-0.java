class Solution {
    public int characterReplacement(String s, int k) {
        int[] freq = new int[26];
        int ln = s.length(), longestSubstr = 0;
        int left = 0, right = 0;
        while (right < ln) {
            freq[s.charAt(right) - 'A']++;
            int maxFreq = 0;
            for (int alpha = 0; alpha < 26; alpha++) {
                maxFreq = Math.max(maxFreq, freq[alpha]);
            }
            int sublen = right - left + 1;
            if ((sublen - maxFreq) > k) {
                freq[s.charAt(left++) - 'A']--;
            }
            longestSubstr = Math.max(longestSubstr, right - left + 1);
            right++;
        }
        return longestSubstr;
    }
}
