class Solution {
    public boolean canIWin(int maxChoosableInteger, int desiredTotal) {
        int sum = maxChoosableInteger * (maxChoosableInteger + 1) / 2;

        if (desiredTotal <= 0) return true;
        if (sum < desiredTotal) return false;

        Boolean[] memo = new Boolean[1 << maxChoosableInteger];

        return dfs(maxChoosableInteger, desiredTotal, 0, memo);
    }

    private boolean dfs(int max, int remaining, int used, Boolean[] memo) {
        if (memo[used] != null) return memo[used];

        for (int i = 1; i <= max; i++) {
            int bit = 1 << (i - 1);

            if ((used & bit) == 0) {
                if (i >= remaining ||
                    !dfs(max, remaining - i, used | bit, memo)) {
                    memo[used] = true;
                    return true;
                }
            }
        }

        memo[used] = false;
        return false;
    }
}