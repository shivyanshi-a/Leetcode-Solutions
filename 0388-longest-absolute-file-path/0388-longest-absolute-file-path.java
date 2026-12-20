class Solution {
    public int lengthLongestPath(String input) {
        String[] lines = input.split("\n");
        int[] pathLength = new int[lines.length + 1];

        int maxLength = 0;

        for (String line : lines) {
            int level = line.lastIndexOf("\t") + 1;
            int nameLength = line.length() - level;

            if (line.contains(".")) {
                maxLength = Math.max(
                    maxLength,
                    pathLength[level] + nameLength
                );
            } else {
                pathLength[level + 1] =
                    pathLength[level] + nameLength + 1;
            }
        }

        return maxLength;
    }
}