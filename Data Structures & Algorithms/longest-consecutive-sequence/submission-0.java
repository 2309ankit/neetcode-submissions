class Solution {
    public int longestConsecutive(int[] nums) {
          Set<Integer> unique = new HashSet<>();

      for(int num : nums){
          unique.add(num);
      }
      int res=0;
      for(int num : unique){
          if(!unique.contains(num-1)){
            int  length =1;
            int current = num+1;
            while(unique.contains(current)){
                current++;
                length++;        
            }
            res= Math.max(res,length);
          }
      }
      return res;
    }
}
