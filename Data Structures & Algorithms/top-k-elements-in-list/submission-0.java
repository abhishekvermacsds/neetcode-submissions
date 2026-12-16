

class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        // Step 1: Create HashMap
        Map<Integer, Integer> freq = new HashMap<>();

        // Step 2: Count frequency
        for (int num : nums) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }

        // Step 3: Store all keys in ArrayList
        List<Integer> list = new ArrayList<>(freq.keySet());

        // Step 4: Sort by frequency (descending order)
        list.sort((a, b) -> Integer.compare(freq.get(b), freq.get(a)));

        // Step 5: Create answer array
        int[] ans = new int[k];

        // Step 6: Store top K elements
        for (int i = 0; i < k; i++) {
            ans[i] = list.get(i);
        }

        return ans;
    }
}