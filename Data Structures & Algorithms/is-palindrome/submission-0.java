class Solution {
    public boolean isPalindrome(String s) {
        if(s.isEmpty()){
            return true;
        }
        int l = 0;
        int r = s.length() - 1;
        while(l<r){
            char leftChar = s.charAt(l);
            char rightChar = s.charAt(r);
            if(!Character.isLetterOrDigit(leftChar)){
                l++;
                continue;
            }
            if(!Character.isLetterOrDigit(rightChar)){
                r--;
                continue;
            }
            char proccessedLeft = Character.toLowerCase(leftChar);
            char proccessedRight = Character.toLowerCase(rightChar);


            if(proccessedLeft != proccessedRight){
                return false;
            }
            l++;
            r--;
        }
        return true;
    }
}
