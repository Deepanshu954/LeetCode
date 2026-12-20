class Solution {
    public int[] twoSum(int[] nums, int target) {
        int n = nums.length;
        int[] res = new int[2];

        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i < n; i++) {
            int rem = target - nums[i];

            if(map.containsKey(rem)) return new int[] {map.get(rem), i};

            map.put(nums[i], i);
        }

        for(int i = 0; i < n; i++) {
            for(int j = i+1; j < n; j++) {
                if(nums[i] + nums[j] == target) return new int[]{i, j};
            }
        }

        return res;
    }
}