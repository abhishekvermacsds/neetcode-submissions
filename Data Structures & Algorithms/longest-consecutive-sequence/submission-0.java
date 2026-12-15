class Solution {
    public int longestConsecutive(int[] nums) {

        // ERROR 1: Method ke andar main() method nahi bana sakte.

        Set<Integer> longConsecSeq = new HashSet<>();

        // ERROR 2: Condition lagakar elements insert nahi karne.
        // Pehle saare elements HashSet mein add karo.

        for (int num : nums) {
            longConsecSeq.add(num);
        }

        int maxLength = 0;

        for (int num : longConsecSeq) {

            // ERROR 3: arr[i-1] previous index ka element hai.
            // num-1 previous consecutive value hai.
            // arr[i-1] se index out of bounds bhi ho sakta hai.

            // Check starting point of sequence
            if (!longConsecSeq.contains(num - 1)) {

                int current = num;
                int length = 1;

                // ERROR 4: Greater than (>) check nahi karna.
                // Exactly +1 value search karni hai.

                while (longConsecSeq.contains(current + 1)) {

                    current++;
                    length++;
                }

                // Update maximum sequence length
                maxLength = Math.max(maxLength, length);
            }

            // ERROR 5: Extra i++ ki zaroorat nahi hai.
        }

        // ERROR 6: HashSet return nahi karna.
        // Longest sequence ki length return karni hai.

        return maxLength;
    }
}