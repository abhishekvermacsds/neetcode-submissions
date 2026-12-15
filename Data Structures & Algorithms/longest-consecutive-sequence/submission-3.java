

class Solution {
    public int longestConsecutive(int[] nums) {

        Set<Integer> longConsecSeq = new HashSet<>();

        for (int num : nums) {
            longConsecSeq.add(num);
        }

        int maxLength = 0;

        for (int num : longConsecSeq) {

            if (!longConsecSeq.contains(num - 1)) {

                int current = num;
                int length = 1;

                while (longConsecSeq.contains(current + 1)) {
                    current++;
                    length++;
                }

                maxLength = Math.max(maxLength, length);
            }
        }

        return maxLength;
    }
}