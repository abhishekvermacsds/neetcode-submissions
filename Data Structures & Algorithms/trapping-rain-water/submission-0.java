class Solution {
    public int trap(int[] height) {

        int left = 0;
        int right = height.length - 1;

        int leftMax = 0;
        int rightMax = 0;
        int water = 0;

        while (left < right) {

            // Process left side
            if (height[left] < height[right]) {

                leftMax = Math.max(leftMax, height[left]);

                water += leftMax - height[left];

                left++;

            } else {

                // Process right side
                rightMax = Math.max(rightMax, height[right]);

                water += rightMax - height[right];

                right--;
            }
        }

        return water;
    }
}
