class Solution {
    public int[] twoSum(int[] numbers, int target) {
       int low=0;
       int high=numbers.length-1;

       while(high>=low){
        int count=numbers[high]+numbers[low];

        if(count>target){
            high--;
        }
        else if(count<target){
            low++;
        }
        else{
            return new int[]{low+1,high+1};
        }

       }
       return null;
    }
}
