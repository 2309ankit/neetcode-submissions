class Solution {
    public int characterReplacement(String s, int k) {
              Map<Character, Integer> map = new HashMap<>();
        int length =0;

        int right = 0;
        int left = 0;
        int maxf = 0;
        int res =0;
        while(right<s.length()){
            map.put(s.charAt(right),map.getOrDefault(s.charAt(right),0)+1);
            maxf = Math.max(maxf,map.get(s.charAt(right)));
            while((right-left+1)-maxf>k){
                char removeChar = s.charAt(left);
                map.put(removeChar,map.getOrDefault(removeChar,0)-1);
                left++;
            }
            res = Math.max(res, right - left + 1);
            right++;
        }
        return res;
    }
}
