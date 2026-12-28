class Solution {
    public List<String> summaryRanges(int[] nums) {
        List<String> res=new ArrayList<>();
        int i=0,start=0,end=0;
        int j=1;
        while(j <= nums.length)
        {
            start=nums[i];
           
            if(j == nums.length || nums[j]-nums[j-1]!=1  )
            {
               end=nums[j-1];
               if (start == end) {
                    res.add(String.valueOf(start));
                } else {
                    res.add(start + "->" + end);
                }
                i=j;
               
            }
           j++;

        }
        return res;
    }
}