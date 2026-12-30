class Solution {
    List<List<Integer>> result = new ArrayList<>();
    List<Integer> perm = new ArrayList<>();
    public List<List<Integer>> permute(int[] nums) {
        backtrack(new boolean[nums.length], nums);
        return result;
    }
    public void backtrack(boolean[] pick, int[] nums){
        if(perm.size()==nums.length){
            result.add(new ArrayList<>(perm));
            return;
        }

        for(int i = 0; i<nums.length; i++){
           if(!pick[i]){
            perm.add(nums[i]);
            pick[i] = true;
            backtrack(pick, nums);
        
            perm.remove(perm.size()-1);
            backtrack(pick, nums);
            pick[i] = false;
           }
        }
    }
}