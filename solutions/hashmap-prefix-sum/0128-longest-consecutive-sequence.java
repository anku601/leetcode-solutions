
class Solution {
    public int longestConsecutive(int[] nums) {

        Set<Integer> set = new HashSet<>();

        for(int num : nums) {
            set.add(num);
        }

        int maxCnt = 0;

        for(int num : set) {

            // Start counting only if num is the beginning
            // of a consecutive sequence
            if(!set.contains(num - 1)) {

                int curr = num;
                int cnt = 1;

                while(set.contains(curr + 1)) {
                    curr++;
                    cnt++;
                }

                maxCnt = Math.max(maxCnt, cnt);
            }
        }

        return maxCnt;
    }
}
