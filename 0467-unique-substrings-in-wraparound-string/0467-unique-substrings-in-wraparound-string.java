class Solution {
    public int findSubstringInWraproundString(String s) {
        int[] count = new int[26];

        int currentLength = 0;

        for (int i = 0; i < s.length(); i++) {
            if (i > 0 &&
                (s.charAt(i) - s.charAt(i - 1) == 1 ||
                 s.charAt(i - 1) == 'z' && s.charAt(i) == 'a')) {
                currentLength++;
            } else {
                currentLength = 1;
            }

            int index = s.charAt(i) - 'a';
            count[index] = Math.max(count[index], currentLength);
        }

        int result = 0;

        for (int value : count) {
            result += value;
        }

        return result;
    }
}