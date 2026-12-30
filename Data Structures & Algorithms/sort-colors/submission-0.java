class Solution {
    public void sortColors(int[] nums) {
        int left = 0;
        int i = 0;
        int right = nums.length-1;

        while(i<=right){
            if(nums[i]==0){
                swap(i,left, nums);
                left++;
            } else if(nums[i]==2){
                swap(i, right, nums);
                right--;
                i--;
            }
            i++;
        }
     }
     public void swap(int a, int b, int[] nums){
        int temp = nums[a];
        nums[a] = nums[b];
        nums[b] = temp;
     }
}