class Solution {
    public int[] getOrder(int[][] tasks) {
        int n = tasks.length;
        int[] result = new int[tasks.length];
        for(int i = 0; i<tasks.length; i++){
            tasks[i] = new int[]{tasks[i][0], tasks[i][1], i};
        }
        Arrays.sort(tasks, Comparator.comparing(t->t[0]));

        PriorityQueue<int[]> minHeap = new  PriorityQueue<>(
            (a,b)->a[0]==b[0]?Integer.compare(a[1], b[1]):Integer.compare(a[0],b[0])
        );

        int i = 0, idx = 0;
        int time = tasks[0][0];
        while(!minHeap.isEmpty() || i<n){
            while(i<n && time>=tasks[i][0]){
                minHeap.offer(new int[]{tasks[i][1], tasks[i][2]});
                i++;
            }
            if(minHeap.isEmpty()){
                time = tasks[i][0];
            }

            else{int[] a = minHeap.poll();
            time = time + a[0];
            result[idx++] = a[1];
            }
        }

        return result;
           
        
    }
}