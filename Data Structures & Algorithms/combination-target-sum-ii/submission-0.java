class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> sublist = new ArrayList<>();
        dfs(result, sublist,candidates, 0, target, 0);
        return result;
    }
    public void dfs(List<List<Integer>> result, List<Integer> sublist, int[] candidates, int i, int target, int currSum){
        if(currSum==target){

            result.add(new ArrayList<>(sublist));
            
        return;
        }
        if(i>=candidates.length){return;}
        if(currSum>target){return;}

        sublist.add(candidates[i]);
        dfs(result, sublist, candidates, i+1, target, currSum+candidates[i]);

        sublist.remove(sublist.size()-1);
        while(i+1<candidates.length && candidates[i]==candidates[i+1]){
        i++;
        }

        dfs(result, sublist, candidates, i+1, target, currSum);
        
        
    }
}