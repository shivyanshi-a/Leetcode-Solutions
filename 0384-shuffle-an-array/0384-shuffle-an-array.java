class Solution {

    private int[] original;
    private int[] nums;
    private Random random = new Random();

    public Solution(int[] nums) {
        this.nums = nums.clone();
        this.original = nums.clone();
    }

    public int[] reset() {
        nums = original.clone();
        return nums;
    }

    public int[] shuffle() {
        int[] result = nums.clone();

        for (int i = result.length - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);

            int temp = result[i];
            result[i] = result[j];
            result[j] = temp;
        }

        return result;
    }
}