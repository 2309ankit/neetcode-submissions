class Solution {

    public String encode(List<String> strs) {
            return strs.stream().map(str->str.length()+"#"+str).collect(Collectors.joining());
        }

        public List<String> decode(String str) {
            List<String> strs = new ArrayList<>();
            int i =0;
            while(i < str.length()) {
                int j = str.indexOf('#', i);
                int length = Integer.parseInt(str.substring(i, j));
                i = j + 1;
                strs.add(str.substring(i, i + length));
                i += length;
            }
            return strs;

        }
}
