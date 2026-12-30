class Solution {
    List<List<Integer>> result = new ArrayList<>();
    List<Integer> perm = new ArrayList<>();
    HashMap<Integer, Integer> map = new HashMap<>();
    public List<List<Integer>> permuteUnique(int[] nums) {
        for(int num: nums){
            map.put(num, map.getOrDefault(num,0)+1);
        }
        dfs(nums);
        return result;
        }

    public void dfs(int[] nums){
        if(perm.size()==nums.length){
            result.add(new ArrayList<>(perm));
            return;
        }
        for(int num: map.keySet()){
            if(map.get(num)>0){
                perm.add(num);
                map.put(num, map.get(num)-1);
                dfs(nums);
                map.put(num, map.getOrDefault(num,0)+1);
                perm.remove(perm.size()-1);
            }
        }
    }
}