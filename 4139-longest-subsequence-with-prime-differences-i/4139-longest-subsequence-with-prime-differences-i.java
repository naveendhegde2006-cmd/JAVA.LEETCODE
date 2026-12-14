class Solution {
    public int longestGoodSubsequence(int[] nums)
     {
        int n=nums.length;
        if(n%2==0)
        return n/2;
        else
        return n/2+1;
    }
}