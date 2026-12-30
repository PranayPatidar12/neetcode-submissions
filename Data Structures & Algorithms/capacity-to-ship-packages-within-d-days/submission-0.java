class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int result = Integer.MAX_VALUE;
        //Find the max 
        int max = 0;
     
        for(int i: weights){
            max = Math.max(max, i);
        }

        //Find the sum
        int sum = 0;
        for(int i = 0; i<weights.length; i++){
            sum = sum+weights[i];
        }

        int left = max;
        int right = sum;

        while(left<=right){
                int mid = left+(right-left)/2;

                if(daysRequired(weights, mid)<=days){
                    result = mid;
                    right = mid-1;
                    }
                else{
                    left = mid+1;
             }
               
                
    }
     return result;
    }

    public int daysRequired(int[] weights, int mid){
        int curr = 0;
        int days = 1;

        for(int weight:weights){

            if(curr+weight>mid){
                days++;
                curr = 0;
            }

            curr = curr+weight;
        }
        return  days;
    }
}