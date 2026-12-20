class Solution {
    public String reverseVowels(String s) {
        char[] arr = s.toCharArray();

        int left = 0, right = arr.length - 1;

        while (left < right) {
            while (left < right && !"aeiouAEIOU".contains(arr[left] + "")) {
                left++;
            }

            while (left < right && !"aeiouAEIOU".contains(arr[right] + "")) {
                right--;
            }

            char temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }

        return new String(arr);
    }
}