class Solution {
    public double[] medianSlidingWindow(int[] nums, int k) {
        TreeMap<Integer, Integer> small = new TreeMap<>();
        TreeMap<Integer, Integer> large = new TreeMap<>();

        int smallSize = 0;
        int largeSize = 0;

        double[] result = new double[nums.length - k + 1];

        for (int i = 0; i < nums.length; i++) {
            int num = nums[i];

            if (small.isEmpty() || num <= small.lastKey()) {
                add(small, num);
                smallSize++;
            } else {
                add(large, num);
                largeSize++;
            }

            if (smallSize > largeSize + 1) {
                int move = small.lastKey();
                remove(small, move);
                add(large, move);
                smallSize--;
                largeSize++;
            } else if (largeSize > smallSize) {
                int move = large.firstKey();
                remove(large, move);
                add(small, move);
                largeSize--;
                smallSize++;
            }

            if (i >= k) {
                int old = nums[i - k];

                if (small.containsKey(old)) {
                    remove(small, old);
                    smallSize--;
                } else {
                    remove(large, old);
                    largeSize--;
                }

                if (smallSize > largeSize + 1) {
                    int move = small.lastKey();
                    remove(small, move);
                    add(large, move);
                    smallSize--;
                    largeSize++;
                } else if (largeSize > smallSize) {
                    int move = large.firstKey();
                    remove(large, move);
                    add(small, move);
                    largeSize--;
                    smallSize++;
                }
            }

            if (i >= k - 1) {
                if (k % 2 == 1) {
                    result[i - k + 1] = small.lastKey();
                } else {
                    result[i - k + 1] =
                        ((double) small.lastKey() + large.firstKey()) / 2.0;
                }
            }
        }

        return result;
    }

    private void add(TreeMap<Integer, Integer> map, int num) {
        map.put(num, map.getOrDefault(num, 0) + 1);
    }

    private void remove(TreeMap<Integer, Integer> map, int num) {
        int count = map.get(num);

        if (count == 1) {
            map.remove(num);
        } else {
            map.put(num, count - 1);
        }
    }
}