class Solution {
    public int maxArea(int[] height) {

        int left=0;
        int right=height.length-1;
        int res=0;
        while(left<right)
        {
            int width=right-left;
            int minheight=Math.min(height[left],height[right]);
            int area=minheight*width;
            res=Math.max(area, res);
            if(height[left]<height[right])
            left++;
            else 
            right--;
        }
        return res;
        
    }
}