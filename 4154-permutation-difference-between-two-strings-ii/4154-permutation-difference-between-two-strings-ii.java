class Solution {
    public long findPermutationDifference(String s, String t) 
    {
        int n = s.length();

        int[][] pos = new int[26][n];
        int[] count = new int[26];

        for (int i = 0; i < n; i++) {
            int c = t.charAt(i) - 'a';
            pos[c][count[c]++] = i;
        }

        int[] used = new int[26];
        long ans = 0;

        for (int i = 0; i < n; i++) {
            int c = s.charAt(i) - 'a';
            int j = pos[c][used[c]++];

            ans += Math.abs(i - j);
        }

        return ans;
    }
}