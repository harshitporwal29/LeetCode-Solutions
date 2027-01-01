class Solution {
    int KA(int[] nums)
    {
        int cursum=nums[0];
        int maxsum=nums[0];
        for(int i=1;i<nums.length;i++)
        {
            cursum = Math.max(cursum+nums[i],nums[i]);
            maxsum = Math.max(cursum,maxsum);
        }
        return maxsum;
    }
     int NKA(int[] nums)
    {
        int cursum=nums[0];
        int minsum=nums[0];
        for(int i=1;i<nums.length;i++)
        {
            cursum = Math.min(cursum+nums[i],nums[i]);
            minsum = Math.min(cursum,minsum);
        }
        return minsum;
    }
    public int maxSubarraySumCircular(int[] nums) {
        int sum=0;
        for(int i=0;i<nums.length;i++)
        {
            sum +=nums[i];
        }
        int Maxsum=KA(nums);
        int Minsum=NKA(nums);
        int Cursum=sum-Minsum;
        if(Maxsum>0)
        return Math.max(Maxsum,Cursum);
        else
        return Maxsum;
    }
}