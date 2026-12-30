    class KthLargest {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        int size;
        int[] arr;
        
        

        public KthLargest(int k, int[] nums) {
            this.size = k;
            this.arr = nums;
            for(int i = 0; i<arr.length; i++){
                minHeap.add(arr[i]);
                 while(minHeap.size()>size){
            minHeap.poll();
           }
            }
           
            
        }
        
        public int add(int val) {
            minHeap.add(val);
           while(minHeap.size()>size){
            minHeap.poll();
           }
           
            
            return minHeap.peek();
           


            
        }
    }

    /**
    * Your KthLargest object will be instantiated and called as such:
    * KthLargest obj = new KthLargest(k, nums);
    * int param_1 = obj.add(val);
    */