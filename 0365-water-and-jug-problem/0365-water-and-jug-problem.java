class Solution {
    public boolean canMeasureWater(int x, int y, int target) {
        if (target > x + y) return false;

        return target == 0 || target % gcd(x, y) == 0;
    }

    private int gcd(int a, int b) {
        if (b == 0) return a;
        return gcd(b, a % b);
    }
}