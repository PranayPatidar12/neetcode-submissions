class Solution {
    public boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length()-1;

        if(s.isEmpty()){return true;}

        while(left<=right){
            char start = s.charAt(left);
            char last = s.charAt(right);

            if(!Character.isLetterOrDigit(start)){
                left++;
            }
            else if(!Character.isLetterOrDigit(last)){
                right--;
            } else{
                if(Character.toLowerCase(start)!=Character.toLowerCase(last)){
                    return false;
                }
                left++;
                right--;
            }
           
        }
        return true;
        
    }
}