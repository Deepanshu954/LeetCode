class Solution {
    public void sortColors(int[] nums) {
        int left = 0;
        int idx = 0;
        int right = nums.length - 1;

        while(idx <= right) {
            if(nums[idx] == 0) {
                swap(nums, left, idx);
                left++;
                idx++;
            } else if(nums[idx] == 1) {
                idx++;
            } else {
                swap(nums, right, idx);
                right--;
            }
        }

    }

    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}