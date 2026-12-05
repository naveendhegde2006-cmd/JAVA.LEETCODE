class Solution {
    public String resultingString(String s) 
    {
        StringBuilder st = new StringBuilder();
        for (char c : s.toCharArray())
         {
            int n = st.length();
            if (n > 0) {
                char last = st.charAt(n - 1);
                if (Math.abs(last-c)==1 || Math.abs(last-c)==25) 
                {
                    st.deleteCharAt(n-1);
                    continue;
                }
            }
            st.append(c);
        }
        return st.toString();
    }
}
