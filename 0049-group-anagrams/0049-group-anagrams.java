class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        HashMap<String, List<String>> map = new HashMap<>();

        for(String s : strs) {

            // Convert string into character array
            char[] arr = s.toCharArray();

            // Sort the characters
            Arrays.sort(arr);

            // Create key
            String key = new String(arr);

            // If key is not present, create a new list
            if(!map.containsKey(key)) {
                map.put(key, new ArrayList<>());
            }

            // Add original string to that key
            map.get(key).add(s);
        }

        return new ArrayList<>(map.values());
    }
}