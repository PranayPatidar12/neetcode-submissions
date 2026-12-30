class Solution {
    public int characterReplacement(String s, int k) {
        HashMap<Character, Integer> map = new HashMap<>();
        int result = 0;
        int left = 0;
        int maxF = 0;
        for(int right = 0; right<s.length(); right++){
    map.put(s.charAt(right), map.getOrDefault(s.charAt(right), 0)+1);
            maxF = Math.max(maxF, map.get(s.charAt(right)));
            int length = right-left+1;
            if((length-maxF)<=k){
                result = Math.max(result, length);
            } else{
                map.put(s.charAt(left), map.get(s.charAt(left))-1);
                left++;
               //Decrease Value of key at left by 1 because we shifted by One
                
            }
            }
            return result;
        }
}
