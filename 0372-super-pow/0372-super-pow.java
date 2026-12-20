class Solution {
    public int superPow(int a, int[] b) {
        int mod = 1337;
        int result = 1;

        for (int digit : b) {
            result = (pow(result, 10, mod) * pow(a, digit, mod)) % mod;
        }

        return result;
    }

    private int pow(int a, int b, int mod) {
        int result = 1;

        a %= mod;

        while (b > 0) {
            if (b % 2 == 1) {
                result = (result * a) % mod;
            }

            a = (a * a) % mod;
            b /= 2;
        }

        return result;
    }
}