class Solution {
    public int[] sortArray(int[] nums) {
        divide(0, nums.length-1, nums);
        return nums;
        
    }

    public void divide(int left, int right, int[] nums){
        if(left>=right){return;}
        int mid = (left+right)/2;
        divide(left, mid, nums);
        divide(mid+1, right, nums);
        conquer(left, mid, right, nums);
        
    }

    public void conquer(int left, int mid, int right, int[] nums){
        List<Integer> temp = new ArrayList<>();
        int i = left;
        int j = mid+1;

        while(i<=mid && j<=right){
            if(nums[i]<=nums[j]){
                temp.add(nums[i]);
                i++;
            } else {
                temp.add(nums[j]);
                j++;

            }
        }

            while(i<=mid){
                temp.add(nums[i]);
                i++;

            }
            while(j<=right){
                temp.add(nums[j]);
                j++;

            }
        
        for(int k = 0; k<temp.size();k++){
            nums[left+k] = temp.get(k);
        }
}
}