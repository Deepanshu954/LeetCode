// class Solution {
//     public int[] rearrangeArray(int[] nums) {
//         int n = nums.length;

//         int[] neg = new int[n/2];
//         int[] pos = new int[n/2];

//         int ni = 0;
//         int pi = 0;

//         for(int num : nums) {
//             if(num < 0) {
//                 neg[ni++] = num;
//             } else pos[pi++] = num;
//         }

//         int idx = 0;

//         for(int i = 0; i < n; i += 2) {
//             nums[i] = pos[idx];
//             nums[i+1] = neg[idx++];
//         }

//         return nums;
//     }
// }

class Solution {
    public int[] rearrangeArray(int[] nums) {
        int n = nums.length;
        int[] res = new int[n];

        int pos = 0;
        int neg = 1;

        for(int num : nums) {
            if(num < 0) {
                res[neg] = num;
                neg += 2;
            } else {
                res[pos] = num;
                pos += 2;
            }
        }

        return res;
    }
}