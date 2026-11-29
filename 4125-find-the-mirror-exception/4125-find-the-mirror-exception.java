class Solution {
    public int findMirrorException(int[] nums) 
    {
        Set<Integer> p=new HashSet<>();
        for(int num:nums)
            {
               p.add(num);
            }
        for(int num:nums)
            {
                int rev=revs(num);
                if(!p.contains(rev))
                return num;
            }
        return -1;
    }
    private int revs(int n)
    {
        int rev=0;
        while(n>0)
        {
            rev=rev*10+(n%10);
            n=n/10;
        }
        return rev;
    }
}