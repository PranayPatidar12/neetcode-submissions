class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int a = 0;
        for(int p: piles){
            a = Math.max(a, p);
        }
        int left = 1;
        int right = a;
        int result = 0;
        
        while(left<=right){
            int mid = left+(right-left)/2;

            double totalTime = 0;
            for(int p: piles){
                totalTime = totalTime+Math.ceil((double)p/mid);}
            if(totalTime<=h){
                result = mid;
                right = mid-1;
                } else{
                left = mid+1;
            }
            }

        return result;

        
    }
}