class Solution {
    public List<String> summaryRanges(int[] nums) 
    {
        List<String> result = new ArrayList<>();
        if(nums.length==0)
            return result;
        int start=nums[0];
        int end=nums[0];

        for(int i=0;i<nums.length-1;i++)
        {
            if( nums[i+1]==nums[i]+1)
            {
                end=nums[i+1];
            }
            else
            {
                if(start==end)
                    result.add(start + "");
                else
                    result.add(start + "->" + end);
                start=nums[i+1];
                end=nums[i+1];
            }
        }
        if(start==end)
        {
            result.add(start + "");
        }
        else
            result.add(start + "->" + end);
        return result;
    }
}