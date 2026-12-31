class Solution {
    public int maxProduct(int[] nums) {
        int min = 1;
        int max = 1;
        int res = nums[0];

        for(int num : nums) {

            if(num < 0) {
                int temp = min;
                min = max;
                max = temp;
            }

            max = max * num;
            if(max < num) max = num;

            min = min * num;
            if(min > num) min = num;

            res = Math.max(max, res);
        }

        return res;
    }
}