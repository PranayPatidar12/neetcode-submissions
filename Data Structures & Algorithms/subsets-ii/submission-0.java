class Solution {
    List<List<Integer>> result = new ArrayList<>();
    List<Integer> subset = new ArrayList<>();

    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        dfs(nums, 0);
        return result;
    }

    public void dfs(int[] nums, int i){
        if(i>=nums.length){
            result.add(new ArrayList<>(subset));
            return;
        }

        subset.add(nums[i]);
        dfs(nums, i+1);

        subset.remove(subset.size()-1);
        while(i+1<nums.length && nums[i]==nums[i+1] ){
            i++;
        }
        dfs(nums, i+1);


    }
}