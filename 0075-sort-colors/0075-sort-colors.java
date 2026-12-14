class Solution {
    public void sortColors(int[] nums) {
        int Zeroes=0;
        int Ones=0;
        int Twoes=0;
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]==0)
            {
                Zeroes++;
            }
            else if(nums[i]==1)
            {
                Ones++;
            }
            else
            {
                Twoes++;
            }
        }
        for(int i=0;i<nums.length;i++)
        {
            if(i<Zeroes)
            {
                nums[i]=0;
            }
            else if(i<Ones+Zeroes)
            {
                nums[i]=1;
            }
            else if(i<Twoes+Ones+Zeroes)
            {
                nums[i]=2;
            }
        }
    }
}