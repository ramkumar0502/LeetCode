class Solution {
    public int majorityElement(int[] nums) {
       Map<Integer,Integer> obj=new HashMap<>();
       int check=nums.length/2;
       int result=0;
       int ans=0;
       for(int i=0;i<nums.length;i++)
       {
         obj.put(nums[i],obj.getOrDefault(nums[i],0)+1);

         ans=obj.get(nums[i]);
         if(ans>check)
         {
            result=nums[i];
            break;
         }
       }
       return result;
      
    }

}