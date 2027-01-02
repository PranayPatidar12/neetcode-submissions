class Solution {
    public boolean canPartitionKSubsets(int[] nums, int k) {
        Arrays.sort(nums);
        reverse(nums);
        int sum = Arrays.stream(nums).sum();
        int target = sum/k;
        if(nums[0]>target){return false;}
        if(sum%k!=0){return false;}
        boolean[] used = new boolean[nums.length];
        Arrays.fill(used, false);
        return dfs(nums, k, 0, target, 0, used);

        
    }
    public int[] reverse(int[] nums){
        int left = 0;
        int right = nums.length-1;
        while(left<right){
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;
            left++;
            right--;
        }
        return nums;
    }
    public boolean dfs(int[] nums, int k, int i, int target, int currSum, boolean[] used){
        if(k==0){return true;}
        if(currSum==target){
            return dfs(nums, k-1, 0, target, 0, used);
        }
        for(int j = i; j<nums.length; j++){
            if(used[j] || (currSum + nums[j])>target){
                continue;
            }
            used[j] = true;
            if(dfs(nums, k, j+1, target, currSum+nums[j], used)){
                return true;
            }
            used[j] = false;
        }
        return false;
    }
}