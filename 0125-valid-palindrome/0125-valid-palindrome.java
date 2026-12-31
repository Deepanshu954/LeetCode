class Solution {
    public boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;

        while(left < right) {
            char l = s.charAt(left);
            char r = s.charAt(right);

            if(l >= 'a' && l <= 'z') {}
            else if(l >= 'A' && l <= 'Z') {
                l = (char)(l - 'A' + 'a');
            } else if(l >= '0' && l <= '9') {}
            else {
                left++;
                continue;
            }

            if(r >= 'a' && r <= 'z') {}
            else if(r >= 'A' && r <= 'Z') {
                r = (char)(r - 'A' + 'a');
            } else if(r >= '0' && r <= '9') {}
            else {
                right--;
                continue;
            }

            if(l != r) return false;
            
            left++;
            right--;
        }

        return true;
    }
}