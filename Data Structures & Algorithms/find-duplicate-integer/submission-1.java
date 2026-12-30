class Solution {
    public int findDuplicate(int[] nums) {
        int m = nums.length;
        int n = m-1;

        int[] arr = new int[nums.length];
        Arrays.fill(arr,0);

        for(int i = 0; i<nums.length; i++){
            if(arr[nums[i]]==1){
                return nums[i];
            }
            else{
                arr[nums[i]]=1;
            }
        

        }
        return -1;
        
    }
}
