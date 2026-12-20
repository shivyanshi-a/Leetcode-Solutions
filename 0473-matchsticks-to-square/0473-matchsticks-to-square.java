class Solution {
    public boolean makesquare(int[] matchsticks) {
        int sum = 0;

        for (int stick : matchsticks) {
            sum += stick;
        }

        if (sum % 4 != 0) return false;

        Arrays.sort(matchsticks);

        int n = matchsticks.length;
        int target = sum / 4;

        if (matchsticks[n - 1] > target) return false;

        reverse(matchsticks);

        int[] sides = new int[4];

        return dfs(matchsticks, sides, 0, target);
    }

    private boolean dfs(int[] nums, int[] sides, int index, int target) {
        if (index == nums.length) {
            return sides[0] == target &&
                   sides[1] == target &&
                   sides[2] == target;
        }

        for (int i = 0; i < 4; i++) {
            if (sides[i] + nums[index] > target) continue;

            sides[i] += nums[index];

            if (dfs(nums, sides, index + 1, target)) {
                return true;
            }

            sides[i] -= nums[index];

            if (sides[i] == 0) break;
        }

        return false;
    }

    private void reverse(int[] nums) {
        int left = 0, right = nums.length - 1;

        while (left < right) {
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;
            left++;
            right--;
        }
    }
}