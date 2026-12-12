class Solution {
    public int pivotIndex(int[] nums) {
        int n = nums.length;

        int leftSum[] = new int[n];
        int rightSum[] = new int[n];

        // Calculate prefix sum
        leftSum[0] = nums[0];

        for (int i = 1; i < n; i++) {
            leftSum[i] = leftSum[i - 1] + nums[i];
        }

        // Calculate suffix sum
        rightSum[n - 1] = nums[n - 1];

        for (int j = n - 2; j >= 0; j--) {
            rightSum[j] = rightSum[j + 1] + nums[j];
        }

        // Find pivot index
        for (int i = 0; i < n; i++) {
            if (leftSum[i] == rightSum[i]) {
                return i;
            }
        }

        return -1;
    }
}
