class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        // Create a HashMap to store groups
        HashMap<String, List<String>> map = new HashMap<>();

        // Traverse every string
        for (String str : strs) {

            // Convert string into character array
            char[] arr = str.toCharArray();

            // Sort the characters
            Arrays.sort(arr);

            // Convert sorted array into string
            String key = new String(arr);

            // Create a new list if key doesn't exist
            if (!map.containsKey(key)) {
                map.put(key, new ArrayList<>());
            }

            // Add original string to its group
            map.get(key).add(str);
        }

        // Return all groups
        return new ArrayList<>(map.values());
    }
}