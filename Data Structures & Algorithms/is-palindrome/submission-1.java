class Solution {
    public boolean isPalindrome(String s) {
        int length = s.length()-1; 
        int fullCheck = 0;
        String check="";
        String straight="";
        s=s.toLowerCase();
        while(length>=0||fullCheck<s.length()){
            char c= s.charAt(length);
            char k=s.charAt(fullCheck);
            int ascii = (int) c;
            int ascii2 = (int) k;
            if((ascii >= 48 && ascii <= 57)  || (ascii >= 97 && ascii <= 122)){
                check = check+s.charAt(length);}
            if((ascii >= 48 && ascii <= 57)  ||  (ascii2 >= 97 && ascii2 <= 122)){
                straight = straight+s.charAt(fullCheck);}
           length--;
           fullCheck++;

        }

        if(straight.equalsIgnoreCase(check))
            return true;
        else
            return false;    

    }
}
