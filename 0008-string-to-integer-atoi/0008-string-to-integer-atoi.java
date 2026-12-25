// class Solution {
//     public int myAtoi(String s) {
//         int res = 0;
//         boolean neg = false;

//         int idx = 0;
//         int n = s.length();

//         while(idx < n && s.charAt(idx) == ' ') idx++;
//         if((idx + 1) < n && s.charAt(idx) == '-') {
//             ++idx;
//             neg = true;
//         }

//         for(int i = idx; i < n; i++) {
//             int ch = s.charAt(i) - '0';

//             if(ch >= 0 && ch <= 9) {
//                 res = (res * 10) + ch;
//             } else break;
//         }

//         return neg ? (-1 * res) : res;
//     }
// }


class Solution {
    public int myAtoi(String s) {
        long res = 0;
        boolean neg = false;

        int idx = 0;
        int n = s.length();

        while(idx < n && s.charAt(idx) == ' ') idx++;
        if((idx + 1) < n && s.charAt(idx) == '-') {
            ++idx;
            neg = true;
        }

        else if((idx + 1) < n && s.charAt(idx) == '+') idx++;

        for(int i = idx; i < n; i++) {
            int ch = s.charAt(i) - '0';

            if(ch >= 0 && ch <= 9) {
                res = (res * 10) + ch;
            } else break;

            if(res > Integer.MAX_VALUE) {
                break;
            }
        }

        if(neg) res *= -1;

        if(res > Integer.MAX_VALUE) return Integer.MAX_VALUE;
        if(res < Integer.MIN_VALUE) return Integer.MIN_VALUE;

        return (int) res;

    }
}