import java.util.HashMap;
import java.util.Map;

class Solution {
    public int maxFrequencyElements(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();
        int maxFreq = 0;

        // 1. Count frequencies and track the highest frequency
        for (int num : nums) {
            int freq = map.getOrDefault(num, 0) + 1;
            map.put(num, freq);
            maxFreq = Math.max(maxFreq, freq);
        }

        // 2. Sum the frequencies of all elements that match maxFreq
        int totalElements = 0;
        for (int freq : map.values()) {
            if (freq == maxFreq) {
                totalElements += freq;
            }
        }

        return totalElements;
    }
}
