class Solution {
    public boolean makesquare(int[] matchsticks) {
        Arrays.sort(matchsticks);
        reverse(matchsticks);
        int sum = Arrays.stream(matchsticks).sum();
        if(sum%4!=0){return false;}
        int[] square = new int[4];  
        return dfs(matchsticks, square, 0, sum);
        
    }

    public int[] reverse(int[] matchsticks){
        int left = 0;
        int right = matchsticks.length-1;
        while(left<right){
            int temp  = matchsticks[left];
            matchsticks[left] = matchsticks[right];
            matchsticks[right] = temp;
            left++;
            right--;
        }
        return matchsticks;
    }

    public boolean dfs(int[] matchsticks, int[] square, int j, int sum){
        if(j==matchsticks.length){
            return square[0]==square[1] && square[1]==square[2] && square[2]==square[3];
           
        }
            
        
        for(int i =0; i<square.length; i++){
            if(square[i]+matchsticks[j]>(sum/4)){continue;}
           
            square[i] = square[i] + matchsticks[j];
            if(dfs(matchsticks, square, j+1, sum)){
                return true;
            }
            square[i] = square[i] - matchsticks[j];
            
            }
            return false;
    }
}