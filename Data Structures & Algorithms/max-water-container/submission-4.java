class Solution {
    public int maxArea(int[] heights) {
      int left = 0;
        int right = heights.length-1 ;
        int area = 0;
        while(right>left){
            int calArea = (right-left)*(Math.min(heights[right],heights[left]));
            area = Math.max(area, calArea);
            if(heights[left]<heights[right]){
               left++;
            }
            else{
                right--;
            }
        }
        return area;
        
    }
}
