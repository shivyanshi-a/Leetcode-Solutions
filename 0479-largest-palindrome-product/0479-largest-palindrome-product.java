class Solution {
    public int largestPalindrome(int n) {
        if (n == 1) return 9;

        long max = (long) Math.pow(10, n) - 1;
        long min = (long) Math.pow(10, n - 1);

        for (long left = max; left >= min; left--) {
            long palindrome = left;
            long x = left;

            while (x > 0) {
                palindrome = palindrome * 10 + x % 10;
                x /= 10;
            }

            for (long i = max; i * i >= palindrome; i--) {
                if (palindrome % i == 0) {
                    long other = palindrome / i;

                    if (other >= min && other <= max) {
                        return (int) (palindrome % 1337);
                    }
                }
            }
        }

        return 0;
    }
}