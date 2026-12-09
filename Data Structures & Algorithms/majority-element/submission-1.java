class Solution {
    public int majorityElement(int[] nums) {
        int maxi = 0;
        int count = 0;
        for (int i = 0; i < nums.length; i++) {
            if (count == 0) {
                maxi = nums[i];
            }
            if (nums[i] == maxi) {
                count++;
            } else {
                count--;
            }
        }
        return maxi;
    }
}