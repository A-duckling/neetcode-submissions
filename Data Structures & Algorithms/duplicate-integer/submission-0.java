class Solution 
{
    public boolean hasDuplicate(int[] nums) 
    {
        boolean ret = false;

        for (int i = 0; !ret && i < nums.length ; i++)
        {
    
            for (int j = 0; !ret && j < nums.length; j++)
            {
                if (i!=j && nums[i] == nums[j])
                {
                    ret = true;
                }
            }
        }
        return ret;
    }
}