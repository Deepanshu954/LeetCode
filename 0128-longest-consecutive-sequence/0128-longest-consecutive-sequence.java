class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for(int num : nums) set.add(num);

        int max = 0;

        for(int s : set) {
            int cnt = 1;

            if(set.contains(s - 1)) continue;
            else {
                while(set.contains(++s)) cnt++;
            }

            if(max < cnt) max = cnt;
            
        }

        return max;

    }
}


// class Solution {
//     public int longestConsecutive(int[] nums) {
//         Set<Integer> set = new HashSet<>();
//         for(int num : nums) set.add(num);

//         int maxCount = 0;

//         for(int s : set){
//             int count = 1;

//             if(set.contains(s-1)) continue;
//             else {
//                 while(set.contains(s+1)){
//                     count++;
//                     s++;
//                 }
//             }

//             if(count > maxCount) maxCount = count;
//         }
//         return maxCount;
//     }
// }

