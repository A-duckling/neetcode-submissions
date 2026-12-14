class Solution {
    public int[] twoSum(int[] nums, int target) 
    {
        int[] ret = new int[2];
        boolean done = false;
        for (int i = 0; !done && i < nums.length; i++)
        {
            for (int j = 0; !done && j < nums.length; j++)
            {
                if (nums[i] + nums[j] == target && i != j)
                {
                    ret[0] = i;
                    ret[1] = j;
                    done = true;
                }
            }
        }    
        return ret;
    }
}
