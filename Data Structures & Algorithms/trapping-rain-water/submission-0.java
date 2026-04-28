class Solution {
    public int trap(int[] height) {
           int result = 0;
        int left = 0;
        int right = height.length - 1;
        int leftMax = height[left];
        int rightMax = height[right];

        while (left < right) {
            if (leftMax < rightMax) {
                left++;
                leftMax = Math.max(leftMax, height[left]);

                result += Math.max(leftMax - height[left], 0);
            } else {
                right--;
                rightMax = Math.max(rightMax, height[right]);
                result += Math.max(rightMax - height[right], 0);
            }

        }
        return result;
    }
}
