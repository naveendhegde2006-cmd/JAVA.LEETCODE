import java.util.*;
class Solution
 {
    public long countPairs(int[] nums, int d) 
    {
        HashMap<Integer, Integer> map=new HashMap<>();
        long count=0;
        for (int j=d;j<nums.length;j++) 
        {
            int sum=0;
            int num=nums[j-d];
            while (num > 0) 
            {
                sum+=num % 10;
                num/=10;
            }
            map.put(sum,map.getOrDefault(sum,0)+1);
            sum=0;
            num=nums[j];
            while (num > 0) 
            {
                sum += num % 10;
                num /= 10;
            }
            count += map.getOrDefault(sum, 0);
        }

        return count;
    }
}