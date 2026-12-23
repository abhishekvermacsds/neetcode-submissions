

class Solution {
    public int subarraySum(int[] nums, int k) {

        int sum = 0;
        int count = 0;

        HashMap<Integer, Integer> hm = new HashMap<>();

        // Starting mein sum zero hai
        hm.put(0, 1);

        for (int i = 0; i < nums.length; i++) {

            // 1. Current element add karo
            sum = sum + nums[i];

            // 2. Kitna hatana hai?
            int required = sum - k;

            // 3. Kya itna sum pehle bana tha?
            if (hm.containsKey(required)) {

                // Jitni baar bana tha utna count badhao
                count = count + hm.get(required);
            }

            // 4. Current sum future ke liye save karo
            hm.put(sum, hm.getOrDefault(sum, 0) + 1);
        }

        return count;
    }
}