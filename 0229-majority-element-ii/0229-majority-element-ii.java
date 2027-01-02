class Solution {
    public List<Integer> majorityElement(int[] nums) {

        List<Integer>list=new ArrayList<>();

        int candidate_1=0;
        int candidate_2=0;
        int count_1=0;
        int count_2=0;

        int majorityElement=nums.length/3;

        for(int i=0;i<nums.length;i++)
        {
            if(count_1==0 && nums[i]!=candidate_2)
            {
                candidate_1=nums[i];
                count_1++;
            }

            else if(count_2==0 && nums[i]!=candidate_1)
            {
                candidate_2=nums[i];
                count_2++;
            }

            else if(nums[i]==candidate_1)
            {
                count_1++;
            }
               else if(nums[i]==candidate_2)
            {
                count_2++;
            }
            else
            {
                count_1--;
                count_2--;
            }
        }

        int c1=0;
        int c2=0;    
       for(int num:nums)
       {
         
        if(num==candidate_1)
        {
           c1++;
        }
        else if(num==candidate_2)
        {
            c2++;
        }
          
       }

       if(c1>majorityElement)
       {
         list.add(candidate_1);
       }
        if(c2>majorityElement)
       {
         list.add(candidate_2);
       }
       return list;
       
    }
}