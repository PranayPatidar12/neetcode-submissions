class Solution {
    public boolean carPooling(int[][] trips, int capacity) {
        Arrays.sort(trips, Comparator.comparing(a->a[1]));
        PriorityQueue<int[]> minHeap = new PriorityQueue<>(
            (a,b)->a[1]-b[1]
        );
        int currPass =0;
        
        for(int i = 0; i<trips.length; i++){
            while(!minHeap.isEmpty() && minHeap.peek()[1]<=trips[i][1]){
                currPass = currPass - minHeap.poll()[0];
            }
            currPass = currPass + trips[i][0];
            if(currPass>capacity){return false;}
            minHeap.offer(new int[]{trips[i][0], trips[i][2]});
           
        }
        return true;
        
    }
}