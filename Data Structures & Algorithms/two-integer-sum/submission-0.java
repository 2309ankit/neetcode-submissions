class Solution {
    public int[] twoSum(int[] nums, int target) {
        
     Map<Integer, Integer> numsMap = new HashMap<>();
        int length = nums.length;
        for (int i = 0; i < length; i++) {
            int complement = target - nums[i];
            if (numsMap.containsKey(complement)) {
                return new int[]{ numsMap.get(complement),i};
            }
            numsMap.put(nums[i],i );
        }
        return new int[] {};
    }
}
