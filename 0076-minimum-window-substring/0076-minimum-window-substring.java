class Solution {
    public String minWindow(String s, String t) {
        if(s.length() < t.length()) return "";
        if(s.equals(t)) return s;

        int[] freq = new int[60];

        for(int i = 0; i < t.length(); i++) {
            freq[t.charAt(i) - 'A']++;
        }

        String res = "";
        int minLen = (int)1e5;

        int left = 0;
        for(int right = 0; right < s.length(); right++) {
            freq[s.charAt(right) - 'A']--;

            if(!check(freq)) continue;

            while(check(freq)) {
                if(right - left + 1 < minLen) {
                    minLen = right - left + 1;
                    res = s.substring(left, right+1);
                }

                freq[s.charAt(left++) - 'A']++;
            }

        }

        return res;
    }

    private boolean check(int[] nums) {
        for(int num : nums) {
            if(num > 0) return false;
        }

        return true;
    }
}