class Solution {
    public long appealSum(String s) {
        long ans = 0;
        int n = s.length();
        int[] lastSeen = new int[26];
        Arrays.fill(lastSeen, -1);

        for (int j = 0; j < n; j++) {
            lastSeen[s.charAt(j) - 'a'] = j;
            for (int i = 0; i < 26; i++) {
                if (lastSeen[i] != -1) {
                    ans += (1 + lastSeen[i]);
                }
            }
        }

        return ans;
    }
}
