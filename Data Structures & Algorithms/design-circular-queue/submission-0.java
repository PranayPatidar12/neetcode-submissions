class ListNode{
    int val;
    ListNode next, prev;
    public ListNode(int val, ListNode next, ListNode prev){
        this.val = val;
        this.next = next;
        this.prev = prev;
    }
}


class MyCircularQueue {

        int space;
        ListNode left, right;
        public MyCircularQueue(int k) {
        this.space = k;
        this.left = new ListNode(0, null, null);
        this.right = new ListNode(0, null, left);
        left.next = right;
        
    }
    
    public boolean enQueue(int value) {
            if(isFull()){
                return false;
            }
            ListNode add = new ListNode(value, right, right.prev);
            right.prev.next = add;
            right.prev = add;
            space--;
            return true;
 }
    
    public boolean deQueue() {
        if(isEmpty()){return false;}
        left.next = left.next.next;
        left.next.prev = left;
        space++;
        return true;

        
    }
    
    public int Front() {
        if(isEmpty()){return -1;}
       else{ return left.next.val;}
        
    }
    
    public int Rear() {
        if(isEmpty()){return -1;}
        else{return right.prev.val;}
        
    }
    
    public boolean isEmpty() {
       if(left.next==right){return true;}
        else{
            return false;
        }
        
    }
    
    public boolean isFull() {
        if(space==0){
            return true;
        }
        else{
            return false;
        }
        
    }
}

/**
 * Your MyCircularQueue object will be instantiated and called as such:
 * MyCircularQueue obj = new MyCircularQueue(k);
 * boolean param_1 = obj.enQueue(value);
 * boolean param_2 = obj.deQueue();
 * int param_3 = obj.Front();
 * int param_4 = obj.Rear();
 * boolean param_5 = obj.isEmpty();
 * boolean param_6 = obj.isFull();
 */