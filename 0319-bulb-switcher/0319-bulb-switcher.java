class Solution {
    public int bulbSwitch(int n) {

        // only perfect squares have an odd number of divisors, so only they stay on
        return (int) Math.sqrt(n);
    }
}