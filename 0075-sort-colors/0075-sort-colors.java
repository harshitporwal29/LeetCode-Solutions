class Solution {
    public void sortColors(int[] nums) {
        int Zeoroes=0;
        int Ones=0;
        
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]==0)
            {
                Zeoroes++;
            }
            if(nums[i]==1)
            {
                Ones++;
            }
        }
        for(int j=0;j<Zeoroes;j++)
        {
            nums[j]=0;
        }
        for(int k=Zeoroes;k<Zeoroes+Ones;k++)
        {
            nums[k]=1;
        }
        for(int l=Zeoroes+Ones;l<nums.length;l++)
        {
            nums[l]=2;
        }
    }
}