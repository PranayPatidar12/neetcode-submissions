class Solution {
    public int firstMissingPositive(int[] nums) {
        boolean[] array = new boolean[nums.length];
        Arrays.fill(array, false);

        for(int i = 0; i<nums.length; i++){
            if(nums[i]>=1 && nums[i]<=nums.length){array[nums[i]-1] = true;}
            }

        for(int i = 0; i<array.length; i++){
            if(array[i]==false){return i+1;}
           
            
        } 
        return nums.length+1;
        
    }
}