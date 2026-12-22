class Solution {
    public boolean hasDuplicate(int[] nums) {

        int n = nums.length;

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {

                // Same elements ka XOR zero hota hai
                if ((nums[i] ^ nums[j]) == 0) {
                    return true;
                }
            }
        }

        return false;
    }
}