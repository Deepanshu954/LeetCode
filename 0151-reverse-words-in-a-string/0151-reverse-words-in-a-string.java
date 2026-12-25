class Solution {
    public String reverseWords(String s) {
        String[] str = s.trim().split("\\s+");

        reverse(str);

        return String.join(" " , str);
    }

    private void reverse(String[] str) {
        int left = 0;
        int right = str.length - 1;

        while( left < right ) {
            String s = str[left];
            str[left] = str[right];
            str[right] = s;

            left++;
            right--;
        }

        return;
    }
}