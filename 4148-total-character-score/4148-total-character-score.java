class Solution {
    public int calculateScore(String word, String chars, int[] limits) 
    {
        int[] count = new int[26];

        for (int i = 0; i < chars.length(); i++) {
            count[chars.charAt(i) - 'a'] = limits[i];
        }

        int ans = 0;

        for (int i = 0; i < word.length(); i++) {
            int idx = word.charAt(i) - 'a';

            if (count[idx] > 0) {
                ans++;
                count[idx]--;
            }
        }

        return ans;
    }
}