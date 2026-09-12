class Solution {

    public String encode(List<String> strs) {
        StringBuilder encoded = new StringBuilder();

        for (String s : strs) {
            encoded.append(s.length())
                   .append("#")
                   .append(s);
        }

        return encoded.toString();
    }

    public List<String> decode(String s) {
        List<String> result = new ArrayList<>();

        int i = 0;

        while (i < s.length()) {
            int j = i;

            // Find the '#'
            while (s.charAt(j) != '#') {
                j++;
            }

            // Get the length
            int length = Integer.parseInt(s.substring(i, j));

            // Start of the actual string
            int start = j + 1;

            // Extract the string
            result.add(s.substring(start, start + length));

            // Move to the next encoded string
            i = start + length;
        }

        return result;
    }
}