class Solution {
    int ROWS;
    int COLS;
    HashSet<Pair<Integer, Integer>> path = new HashSet<>();
    public boolean exist(char[][] board, String word) {
        ROWS = board.length;
        COLS = board[0].length;
       for(int i = 0; i<board.length; i++){
                for(int j = 0; j<board[0].length; j++){
                    if(dfs(i, j, 0, board, word)){
                        return true;
                    }
               
            }
        }
        return false;
    }

    public boolean dfs(int r, int c, int i, char[][] board, String word){
        if(i==word.length()){return true;}
        if(r<0 || c<0 || r>=ROWS || c>= COLS || word.charAt(i)!=board[r][c]
        || path.contains(new Pair<>(r,c))
        ){
            return false;
        }
        path.add(new Pair<>(r,c));
        boolean result = dfs(r+1, c, i+1, board, word) ||
                        dfs(r-1, c, i+1, board, word) ||
                        dfs(r, c+1, i+1, board, word) ||
                        dfs(r, c-1, i+1, board, word);
        path.remove(new Pair<>(r,c));
        return result;

    }


}