class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> anagramGroups = new HashMap<>();

        for (String str : strs) {
            String key = compress(str.toCharArray());
            anagramGroups.computeIfAbsent(key, k -> new ArrayList<>()).add(str);
        }

        return new ArrayList<>(anagramGroups.values());
    }

    private String compress(char[] chars) {
        if (chars.length == 0) {
            return "";
        }

        Arrays.sort(chars);
        StringBuilder sb = new StringBuilder();
        int left = 0;

        for (int right = 0; right < chars.length; right++) {
            if (chars[left] != chars[right]) {
                sb.append(chars[left]).append(right - left);
                left = right;
            }
        }

        // Flush the last group
        sb.append(chars[left]).append(chars.length - left);
        return sb.toString();
    }
}