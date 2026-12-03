import java.util.Scanner;
import java.util.Arrays;
class Solution
 {
    public int searchInsert(int[] nums, int target)
     {
        int pos=-1;
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]==target)
            {
                pos=i;
                break;
            }
            else
            {
                if(target<nums[i])
                {
                    pos=i;
                    break;
                }
            }
        }
        if(pos>=0)
        {
            return pos;
        }
        else
          {
            return nums.length;
          }
    }
    
    }
