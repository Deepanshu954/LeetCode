class Solution {

    public long subArrayRanges(int[] nums) {
        int[] neg = negate(nums);

        return sumOfMax(nums) + sumOfMax(neg);
    }

    private int[] negate(int[] nums) {
        int n = nums.length;
        int[] neg = new int[n];

        for (int i = 0; i < n; i++) {
            neg[i] = -nums[i];
        }

        return neg;
    }

    private long sumOfMax(int[] nums) {
        int n = nums.length;
        Stack<Integer> st = new Stack<>();
        long sum = 0;

        for (int i = 0; i <= n; i++) {
            while (!st.isEmpty() && (i == n || nums[st.peek()] <= nums[i])) {
                int mid = st.pop();
                int l = st.isEmpty() ? -1 : st.peek();

                sum += (long) nums[mid] * (mid - l) * (i - mid);
            }

            st.push(i);
        }

        return sum;
    }
}