class Solution {
    public boolean isRectangleCover(int[][] rectangles) {
        int minX = Integer.MAX_VALUE;
        int minY = Integer.MAX_VALUE;
        int maxX = Integer.MIN_VALUE;
        int maxY = Integer.MIN_VALUE;

        long area = 0;
        Set<String> corners = new HashSet<>();

        for (int[] r : rectangles) {
            minX = Math.min(minX, r[0]);
            minY = Math.min(minY, r[1]);
            maxX = Math.max(maxX, r[2]);
            maxY = Math.max(maxY, r[3]);

            area += (long) (r[2] - r[0]) * (r[3] - r[1]);

            int[][] points = {
                {r[0], r[1]},
                {r[0], r[3]},
                {r[2], r[1]},
                {r[2], r[3]}
            };

            for (int[] p : points) {
                String key = p[0] + "," + p[1];

                if (!corners.add(key)) {
                    corners.remove(key);
                }
            }
        }

        long expectedArea =
            (long) (maxX - minX) * (maxY - minY);

        if (area != expectedArea) return false;

        Set<String> expected = new HashSet<>();
        expected.add(minX + "," + minY);
        expected.add(minX + "," + maxY);
        expected.add(maxX + "," + minY);
        expected.add(maxX + "," + maxY);

        return corners.equals(expected);
    }
}