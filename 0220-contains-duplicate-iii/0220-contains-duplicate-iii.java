
import java.util.*;

class Solution {
    public boolean containsNearbyAlmostDuplicate(int[] nums, int indexDiff, int valueDiff) {
        if (indexDiff <= 0 || valueDiff < 0) {
            return false;
        }

        TreeSet<Long> set = new TreeSet<>();

        for (int i = 0; i < nums.length; i++) {
            long value = nums[i];

            Long ceiling = set.ceiling(value);

            if (ceiling != null && ceiling - value <= valueDiff) {
                return true;
            }

            Long floor = set.floor(value);

            if (floor != null && value - floor <= valueDiff) {
                return true;
            }

            set.add(value);

            if (set.size() > indexDiff) {
                set.remove((long) nums[i - indexDiff]);
            }
        }

        return false;
    }
}
