class Solution {
    public int majorityElement(int[] nums) {
       Map<Integer,Integer> obj=new HashMap<>();
       int check=nums.length/2;
       int result=0;
       int ans=0;
       for(int i=0;i<nums.length;i++)
       {
         obj.put(nums[i],obj.getOrDefault(nums[i],0)+1);
       }
       for(Map.Entry<Integer,Integer> entry: obj.entrySet())
       {
          result=entry.getKey();
          int value=entry.getValue();
          if(value>check)
          {
           ans=result;
          }
       }
       return ans;
    }

}