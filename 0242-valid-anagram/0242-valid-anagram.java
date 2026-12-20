class Solution {
    public boolean isAnagram(String s, String t) {
        int[] st = new int[26];

        for(char c : s.toCharArray()){
            st[c - 'a']++;
        }
        int[] ts = new int[26];

        for(char c : t.toCharArray()){
            ts[c - 'a']++;
        }

        for(int i = 0; i < 26; i++){
            if(st[i] != ts[i]) return false;
        }
        return true;
    }
}