class Solution {
    List<String> result = new ArrayList<>();
    StringBuilder sb  =  new StringBuilder();
    public List<String> generateParenthesis(int n) {
        dfs(n, 0, 0);
        return result;
        
    }
    public void dfs(int n, int open, int close){
        if(open==n && close==n){
            result.add(sb.toString());
            return;
        }
       
        if(open<n){
            sb.append("(");
            dfs(n, open+1, close);
            sb.deleteCharAt(sb.length()-1);
        }

        if(open>close){
            sb.append(")");
            dfs(n, open, close+1);
            sb.deleteCharAt(sb.length()-1);
        }


    }
}