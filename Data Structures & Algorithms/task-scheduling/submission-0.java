class Solution {
    public int leastInterval(char[] tasks, int n) {
        HashMap<Character, Integer> map = new HashMap<>();
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Comparator.reverseOrder());
        Queue<int[]> que = new ArrayDeque<>(); //offer, poll, peek
        int time = 0;

        for(int i = 0; i<tasks.length; i++){
            map.put(tasks[i], map.getOrDefault(tasks[i],0)+1);
        }

        for(Integer value: map.values()){
            maxHeap.offer(value);
        }

        while(!maxHeap.isEmpty() || !que.isEmpty()){
            time++;
            if(maxHeap.isEmpty()){
                time = que.peek()[1];
            }
            else{
                int count = maxHeap.poll()-1;
                if(count>0){
                    que.offer(new int[]{count, time+n});
                }
            }
            if(!que.isEmpty() && time==que.peek()[1]){
                maxHeap.offer(que.poll()[0]);
            }

        }
        return time;
    }
}