class Solution {
    public int maxProduct(int[] nums) {
        
        int current_product;
        int max_product=Integer.MIN_VALUE;

        for(int i=0;i<nums.length;i++)
        {
            current_product=1;
            for(int j=i;j<nums.length;j++)
            {
               current_product=current_product*nums[j];
               max_product=Math.max(max_product,current_product);
            }
        }
     
     return max_product;
        
    }
}