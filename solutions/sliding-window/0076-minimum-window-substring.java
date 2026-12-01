class Solution {
    public String minWindow(String s, String t) {

        int n = s.length();
        int m = t.length();

        int start = 0;
        int end = 0;

        int startInd = -1;
        int minLen = Integer.MAX_VALUE;

        int[] hashMap = new int[256];

        for (int i = 0; i < m; i++) {
            hashMap[t.charAt(i)]++;
        }

        int cnt = 0;

        while (end < n) {

            if (hashMap[s.charAt(end)] > 0) {
                cnt++;
            }

            hashMap[s.charAt(end)]--;

            while (cnt == m) {

                if (end - start + 1 < minLen) {
                    minLen = end - start + 1;
                    startInd = start;
                }

                hashMap[s.charAt(start)]++;

                if (hashMap[s.charAt(start)] > 0) {
                    cnt--;
                }

                start++;
            }

            end++;
        }

        if (startInd == -1) {
            return "";
        }

        return s.substring(startInd, startInd + minLen);
    }
}