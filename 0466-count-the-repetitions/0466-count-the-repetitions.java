class Solution {
    public int getMaxRepetitions(String s1, int n1, String s2, int n2) {
        if (n1 == 0) return 0;

        int[] repeatCount = new int[n1 + 1];
        int[] nextIndex = new int[n1 + 1];

        int index = 0;
        int count = 0;

        for (int i = 1; i <= n1; i++) {
            for (int j = 0; j < s1.length(); j++) {
                if (s1.charAt(j) == s2.charAt(index)) {
                    index++;

                    if (index == s2.length()) {
                        index = 0;
                        count++;
                    }
                }
            }

            repeatCount[i] = count;
            nextIndex[i] = index;

            for (int j = 0; j < i; j++) {
                if (nextIndex[j] == index) {
                    int preCount = repeatCount[j];
                    int patternCount = (repeatCount[i] - preCount) *
                                       ((n1 - j) / (i - j));

                    int remaining = (n1 - j) % (i - j);

                    return (preCount + patternCount +
                            (repeatCount[j + remaining] - preCount)) / n2;
                }
            }
        }

        return repeatCount[n1] / n2;
    }
}