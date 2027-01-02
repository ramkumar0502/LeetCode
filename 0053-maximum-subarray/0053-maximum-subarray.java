class Solution {
    public int maxSubArray(int[] nums) 
     {
       int current_sum=0;
        int sum;
        int max_sum=Integer.MIN_VALUE;
        for(int i=0;i<nums.length;i++)
        {
            sum=0;
            sum=nums[i]+current_sum;
            current_sum=nums[i]>=sum? nums[i]:sum; 
            max_sum=max_sum>current_sum ? max_sum:current_sum;
        }
        return max_sum;
    }
}