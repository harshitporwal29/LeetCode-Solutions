class Solution {
    public void swap(int[] nums,int a, int b)
    {
        int temp = nums[a];
        nums[a]=nums[b];
        nums[b]=temp;
    }
    public void sortColors(int[] nums) {
        int i=0,j=0,k=nums.length-1;
        while(j<=k)
        {
            if(nums[j]==0)
            {
                swap(nums,j,i);
                j++;
                i++;
            }
            else if(nums[j]==1)
            {
                j++;
            }
            else
            {
                swap(nums,j,k);
                k--;
            }
        }
    }
}