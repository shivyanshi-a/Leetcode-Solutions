class Solution {
    public int strongPasswordChecker(String password) {
        int n = password.length();

        boolean lower = false, upper = false, digit = false;

        for (char c : password.toCharArray()) {
            if (Character.isLowerCase(c)) lower = true;
            else if (Character.isUpperCase(c)) upper = true;
            else if (Character.isDigit(c)) digit = true;
        }

        int missing = (lower ? 0 : 1) +
                      (upper ? 0 : 1) +
                      (digit ? 0 : 1);

        int[] replace = new int[3];
        int changes = 0;

        for (int i = 0; i < n;) {
            int j = i;
            while (j < n && password.charAt(j) == password.charAt(i)) {
                j++;
            }

            int len = j - i;
            if (len >= 3) {
                changes += len / 3;
                replace[len % 3]++;
            }
            i = j;
        }

        if (n < 6) {
            return Math.max(missing, 6 - n);
        }

        if (n <= 20) {
            return Math.max(missing, changes);
        }

        int delete = n - 20;

        int use = Math.min(delete, replace[0]);
        changes -= use;
        delete -= use;

        use = Math.min(delete, replace[1] * 2);
        changes -= use / 2;
        delete -= use;

        changes -= delete / 3;

        return (n - 20) + Math.max(missing, changes);
    }
}