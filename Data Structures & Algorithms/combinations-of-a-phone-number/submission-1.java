class Solution {
    List<String> result = new ArrayList<>();
    StringBuilder sb = new StringBuilder();
    
    public List<String> letterCombinations(String digits) {
        if(digits.length()==0){
            return result;
        }
        HashMap<String, String> map =  new HashMap<>();
        map.put("2", "abc");
        map.put("3", "def");
        map.put("4", "ghi");
        map.put("5", "jkl");
        map.put("6", "mno");
        map.put("7", "pqrs");
        map.put("8", "tuv");
        map.put("9", "wxyz");
        
        dfs(digits, 0, map);
        return result;
        

    }
    public void dfs(String digits, int i, HashMap<String, String> map){
        if(i==digits.length()){
            result.add(sb.toString());
            return;
        }
        String letters = map.get(String.valueOf(digits.charAt(i)));
        for( char c: letters.toCharArray()){
            sb.append(c); 
            dfs(digits, i+1, map);
            sb.deleteCharAt(sb.length()-1);

        }
        

    }
}