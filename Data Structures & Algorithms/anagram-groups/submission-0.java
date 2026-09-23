import java.util.*;

class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        // Use a List<String> as the map value to store all words that share the same sorted key
        HashMap<String, List<String>> map = new HashMap<>();

        for (int i = 0; i < strs.length; i++) {
            char[] inch = strs[i].toCharArray();
            
            // 1. CRITICAL: Sort the character array so anagrams match the same key
            Arrays.sort(inch); 
            String sortedKey = new String(inch);
            
            // 2. If the sorted key isn't in the map, initialize a fresh list for it
            if (!map.containsKey(sortedKey)) {
                map.put(sortedKey, new ArrayList<>());
            }
            
            // 3. Add the ORIGINAL word (strs[i]) to its corresponding anagram group
            map.get(sortedKey).add(strs[i]);
        }
        
        // 4. Wrap all the grouped lists together and return them
        return new ArrayList<>(map.values());
    }
}
