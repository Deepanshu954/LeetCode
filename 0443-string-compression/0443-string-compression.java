class Solution {
    public int compress(char[] chars) {
        // char + " " + (right - left + 1)

        StringBuilder sb = new StringBuilder();

        int left = 0;
        for(int right = 0; right < chars.length; right++) {
            if(chars[left] != chars[right]) {
                sb.append(chars[left]);
                int cnt = right - left;
                if(cnt > 1) sb.append(cnt);

                left = right;
            }

            if(right == (chars.length - 1)) {
                sb.append(chars[left]);
                int cnt = right - left + 1;
                if(cnt > 1) sb.append(right - left + 1);
            }
        }

        for(int i = 0; i < sb.length(); i++) {
            chars[i] = sb.charAt(i);
        }

        return sb.length();
    }
}