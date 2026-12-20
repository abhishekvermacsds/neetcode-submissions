class Solution {
    public int[] getConcatenation(int[] nums) {

        int a = nums.length;
        int[] numsfinal = new int[2 * a];

        for (int i = 0; i < a; i++) {
            numsfinal[i] = nums[i];
            numsfinal[a + i] = nums[i];
        }

        return numsfinal;
    }
}