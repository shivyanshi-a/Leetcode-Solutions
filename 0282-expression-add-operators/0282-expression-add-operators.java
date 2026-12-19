import java.util.*;

class Solution {
    List<String> result = new ArrayList<>();

    public List<String> addOperators(String num, int target) {
        backtrack(num, target, 0, 0, 0, "");
        return result;
    }

    private void backtrack(String num, int target, int index,
                           long value, long prev, String path) {

        if (index == num.length()) {
            if (value == target) {
                result.add(path);
            }
            return;
        }

        for (int i = index; i < num.length(); i++) {

            if (i > index && num.charAt(index) == '0') {
                break;
            }

            String part = num.substring(index, i + 1);
            long curr = Long.parseLong(part);

            if (index == 0) {
                backtrack(num, target, i + 1,
                          curr, curr, part);
            } else {
                backtrack(num, target, i + 1,
                          value + curr, curr,
                          path + "+" + part);

                backtrack(num, target, i + 1,
                          value - curr, -curr,
                          path + "-" + part);

                backtrack(num, target, i + 1,
                          value - prev + prev * curr,
                          prev * curr,
                          path + "*" + part);
            }
        }
    }
}