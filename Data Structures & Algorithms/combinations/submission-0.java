class Solution {
    List<List<Integer>> result = new ArrayList<>();
    List<Integer> sublist = new ArrayList<>();
        public List<List<Integer>> combine(int n, int k) {
            dfs(1, k, n);
            return result;
    }
    public void dfs(int i, int k, int n){
        if(sublist.size()==k){
            result.add(new ArrayList<>(sublist));
           return;
        }
        if(i>n){
            return;
        }
        

        sublist.add(i);
        dfs(i+1, k, n);

        sublist.remove(sublist.size()-1);
        dfs(i+1, k, n);
        
    }
}