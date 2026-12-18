
class Solution {
    public List<List<Integer>> threeSum(int[] nums) {

        Set<List<Integer>> result = new HashSet<>();

        int n = nums.length;
        int target = 0;

        // Sort the array
        Arrays.sort(nums);

        for (int i = 0; i < n - 2; i++) {

            int j = i + 1;
            int k = n - 1;

            while (j < k) {

                int sum = nums[i] + nums[j] + nums[k];

                if (sum == target) {

                    List<Integer> temp = new ArrayList<>();

                    temp.add(nums[i]);
                    temp.add(nums[j]);
                    temp.add(nums[k]);

                    result.add(temp);

                    j++;
                    k--;

                } else if (sum < target) {

                    j++; // Increase the sum

                } else {

                    k--; // Decrease the sum
                }
            }
        }

        return new ArrayList<>(result);
    }
}