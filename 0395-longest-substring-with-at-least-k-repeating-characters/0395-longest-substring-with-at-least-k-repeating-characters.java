class Solution {
    public int longestSubstring(String s, int k) {
        int result = 0;

        for (int unique = 1; unique <= 26; unique++) {
            int[] freq = new int[26];
            int left = 0, right = 0;
            int uniqueCount = 0;
            int countAtLeastK = 0;

            while (right < s.length()) {
                if (uniqueCount <= unique) {
                    int index = s.charAt(right) - 'a';

                    if (freq[index] == 0) uniqueCount++;
                    freq[index]++;

                    if (freq[index] == k) countAtLeastK++;

                    right++;
                } else {
                    int index = s.charAt(left) - 'a';

                    if (freq[index] == k) countAtLeastK--;
                    freq[index]--;

                    if (freq[index] == 0) uniqueCount--;

                    left++;
                }

                if (uniqueCount == unique &&
                    uniqueCount == countAtLeastK) {
                    result = Math.max(result, right - left);
                }
            }
        }

        return result;
    }
}