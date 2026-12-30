class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> list = new ArrayList<>();
        Arrays.sort(nums);

        for(int i = 0; i<nums.length; i++){
            int left = i+1;
            int right = nums.length-1;
            int curr = nums[i];
            if(curr>0){break;}
            if(i>0 && nums[i]==nums[i-1]){continue;}

            while(left<right){
                if(curr+nums[left]+nums[right]<0){
                    left++;
                } else if(curr+nums[left]+nums[right]>0){
                    right--;
                } else{
                    list.add(Arrays.asList(curr, nums[left], nums[right]));
                    left++;
                    right--;
                    while(left<right && nums[left]==nums[left-1]){
                        left++;
                    }
                    }
            }
        }
        return list;


        
        
    }
}