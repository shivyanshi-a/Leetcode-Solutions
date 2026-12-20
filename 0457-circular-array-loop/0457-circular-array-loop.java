class Solution {
    public boolean circularArrayLoop(int[] nums) {
        int n = nums.length;

        for (int i = 0; i < n; i++) {
            if (nums[i] == 0) continue;

            int slow = i;
            int fast = i;
            boolean forward = nums[i] > 0;

            while (true) {
                slow = next(nums, slow, forward);
                if (slow == -1) break;

                fast = next(nums, fast, forward);
                if (fast == -1) break;

                fast = next(nums, fast, forward);
                if (fast == -1) break;

                if (slow == fast) return true;
            }

            int j = i;
            while (nums[j] != 0 && (nums[j] > 0) == forward) {
                int nextIndex = getNext(nums, j);
                nums[j] = 0;
                j = nextIndex;
            }
        }

        return false;
    }

    private int next(int[] nums, int index, boolean forward) {
        if (nums[index] == 0 || (nums[index] > 0) != forward) {
            return -1;
        }

        int nextIndex = getNext(nums, index);

        if (nextIndex == index) return -1;

        return nextIndex;
    }

    private int getNext(int[] nums, int index) {
        int n = nums.length;
        return ((index + nums[index]) % n + n) % n;
    }
}