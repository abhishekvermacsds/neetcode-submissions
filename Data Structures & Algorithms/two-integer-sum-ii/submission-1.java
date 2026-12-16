class Solution {
    public int[] twoSum(int[] numbers, int target) {

        int left = 0;
        int right = numbers.length - 1;

        while (left < right) {

            // Calculate sum
            int sum = numbers[left] + numbers[right];

            // Target found
            if (sum == target) {
                return new int[]{left + 1, right + 1};
            }

            // Sum is smaller, increase left pointer
            else if (sum < target) {
                left++;
            }

            // Sum is greater, decrease right pointer
            else {
                right--;
            }
        }

        return new int[]{-1, -1};
    }
}