class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> sublist = new ArrayList<>();
        dfs(result, sublist, candidates, target, 0, 0);
        return result;
        
    }
    public void dfs(List<List<Integer>> result, List<Integer> sublist, int[] candidates, int target, int i, int currSum){
        if(currSum==target){result.add(new ArrayList<>(sublist));
        return;}
        if(i>=candidates.length){
       
        return;
        }
        if(currSum>target){
            return;
        }
        

        sublist.add(candidates[i]);
        dfs(result, sublist, candidates, target, i, currSum+candidates[i]);

        sublist.remove(sublist.size()-1);
        dfs(result, sublist, candidates, target, i+1, currSum);
        

    }
}