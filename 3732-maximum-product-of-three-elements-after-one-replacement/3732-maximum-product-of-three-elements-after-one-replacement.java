class Solution {
    public long maxProduct(int[] nums) {
        int max1 = 0;
        int max2 = 0;

        for(int num : nums) {
            if(num < 0) num *= -1;

            if(max1 < num) {
                max2 = max1;
                max1 = num;
            } else if(max2 < num) {
                max2 = num;
            }
        }

        if(max2 == 0) return 0;

        return (long)max1 * (long)max2 * 100000;
    }
}