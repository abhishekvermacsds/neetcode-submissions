class Solution {
    public boolean validPalindrome(String s) {

        // Check original string
        String rev = new StringBuilder(s).reverse().toString();

        if (s.equals(rev)) {
            return true;
        }

        // Delete one character at a time
        for (int i = 0; i < s.length(); i++) {

            StringBuilder sb = new StringBuilder(s);

            sb.deleteCharAt(i);

            String temp = sb.toString();

            String reverse = sb.reverse().toString();

            // Check palindrome after deletion
            if (temp.equals(reverse)) {
                return true;
            }
        }

        return false;
    }
}