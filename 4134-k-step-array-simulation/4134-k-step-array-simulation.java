class Solution {
    public int[] simulateArray(int[] nums, int k) 
    {
         int n = nums.length;

        while (k-- > 0) {
            int[] updated = nums.clone();

            for (int i = 0; i < n; i++) {
                if (i > 0 && nums[i] > nums[i - 1]) {
                    updated[i]++;
                }

                if (i < n - 1 && nums[i] <= nums[i + 1]) {
                    updated[i]--;
                }
            }

            nums = updated;
        }

        return nums;
    }
}