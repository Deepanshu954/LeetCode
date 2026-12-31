class Solution {
    public String frequencySort(String s) {

        int[][] freq = new int[128][2];

        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i)][0] = s.charAt(i);
            freq[s.charAt(i)][1]++;
        }

        Arrays.sort(freq, (a, b) -> b[1] - a[1]);

        StringBuilder sb = new StringBuilder();

        for (int[] f : freq) {
            if (f[1] > 0) {
                sb.append(String.valueOf((char) f[0]).repeat(f[1]));
            }
        }

        return sb.toString();
    }
}