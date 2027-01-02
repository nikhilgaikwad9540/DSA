class Solution {
    public int lengthOfLongestSubstring(String s) {
        int res = 0;
        char[] arr = s.toCharArray();

        for (int i = 0; i < arr.length; i++) {
            int cnt = 0;
            boolean[] visited = new boolean[128];

            for (int j = i; j < arr.length; j++) {

                if (visited[arr[j]]) {
                    break;
                }

                visited[arr[j]] = true;
                cnt++;
            }

            if (res < cnt) {
                res = cnt;
            }
        }

        return res;
    }
}