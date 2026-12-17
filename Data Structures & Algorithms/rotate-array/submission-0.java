class Solution {
    public void rotate(int[] nums, int k) {

        int n = nums.length;
        if (n == 0) return;

        k = k % n;

        for (int j = 0; j < k; j++) {

            // Store last element
            int temp = nums[n - 1];

            // Shift all elements by one position
            for (int i = n - 1; i > 0; i--) {
                nums[i] = nums[i - 1];
            }

            // Place last element at index 0
            nums[0] = temp;
        }
    }
}