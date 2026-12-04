class Solution {
    public int firstMatchingIndex(String s) {
        int n = s.length();

        int left = -1;
        int right = n;

        while(left <= right) {
            if(s.charAt(++left) == s.charAt(--right)) return left;
        }

        return -1;
    }
}