class Solution {
    public int maxSumSubmatrix(int[][] matrix, int k) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int result = Integer.MIN_VALUE;

        for (int left = 0; left < cols; left++) {
            int[] sums = new int[rows];

            for (int right = left; right < cols; right++) {
                for (int i = 0; i < rows; i++) {
                    sums[i] += matrix[i][right];
                }

                TreeSet<Integer> set = new TreeSet<>();
                set.add(0);

                int prefix = 0;

                for (int sum : sums) {
                    prefix += sum;

                    Integer target = set.ceiling(prefix - k);

                    if (target != null) {
                        result = Math.max(result, prefix - target);
                    }

                    set.add(prefix);
                }

                if (result == k) return k;
            }
        }

        return result;
    }
}