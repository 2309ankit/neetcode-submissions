class Solution {
    public List<List<Integer>> threeSum(int[] numbers) {
         Arrays.sort(numbers);
        List<List<Integer>> res = new ArrayList<>();
        for(int i = 0; i < numbers.length; i++){
            if (numbers[i] > 0) break;
            int left = i+1;
            int right = numbers.length -1;
            if (i > 0 && numbers[i] == numbers[i - 1]) continue;
            while(left < right){
                int sum = numbers[i] +numbers[left]+numbers[right];

                if(sum == 0){
                    res.add(Arrays.asList(numbers[i],numbers[left],numbers[right]));
                    left++;
                    right--;
                    while (left < right && numbers[left] == numbers[left - 1]) left++;
                }
                else if(sum > 0){
                    right--;
                }
                else{
                    left++;
                }

        }
        }
        return res;
    }
}
