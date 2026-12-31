class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;

        int idx = 0;

        while(idx < n) {
            if(nums[idx] >= n) {
                idx++;
                continue;
            }
            if(nums[idx] == nums[nums[idx]]) {
                idx++;
                continue;
            }

            int temp = nums[idx];
            nums[idx] = nums[temp];
            nums[temp] = temp;
        }

        for(int i = 0; i < n; i++) {
            if(nums[i] != i) return i;
        }

        return n;
    }
}