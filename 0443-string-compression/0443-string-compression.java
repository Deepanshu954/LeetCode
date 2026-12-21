class Solution {
    public int compress(char[] chars) {
        int n = chars.length;
        int readIdx = 0;
        int writeIdx = 0;

        while(readIdx < n) {
            char curr = chars[readIdx];
            int groupStart = readIdx;

            while(readIdx < n && chars[readIdx] == curr) {readIdx++;}

            chars[writeIdx++] = curr;
            int len = readIdx - groupStart;

            if(len == 1) continue;
            
            // for(char dig : String.valueOf(len).toCharArray()) {
            //     chars[writeIdx++] = dig;
            // }

            String str = Integer.toString(len);
            for(char s : str.toCharArray()) {
                chars[writeIdx++] = s;
            }
        }


        return writeIdx;
    }
}

// class Solution {
//     public int compress(char[] chars) {
//         // char + " " + (right - left + 1)

//         StringBuilder sb = new StringBuilder();

//         int left = 0;
//         for(int right = 0; right < chars.length; right++) {
//             if(chars[left] != chars[right]) {
//                 sb.append(chars[left]);
//                 int cnt = right - left;
//                 if(cnt > 1) sb.append(cnt);

//                 left = right;
//             }

//             if(right == (chars.length - 1)) {
//                 sb.append(chars[left]);
//                 int cnt = right - left + 1;
//                 if(cnt > 1) sb.append(right - left + 1);
//             }
//         }

//         for(int i = 0; i < sb.length(); i++) {
//             chars[i] = sb.charAt(i);
//         }

//         return sb.length();
//     }
// }