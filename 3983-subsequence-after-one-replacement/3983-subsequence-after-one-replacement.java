
class Solution {
    public boolean canMakeSubsequence(String s, String t) 
    {
        int n = s.length();
        if (n > t.length()) 
        return false;
        int a = 0, b = 0;
        for (int j = 0; j < t.length(); j++)
         {
            if (b < n && s.charAt(b) == t.charAt(j)) 
            {
                b++;
            }
            b = Math.max(b, a + 1);
            if (a < n && s.charAt(a) == t.charAt(j)) 
            {
                a++;
            }
        }
        return b >= n;
    }
}
