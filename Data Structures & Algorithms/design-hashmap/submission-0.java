class MyHashMap {
    int[] data;

    
    public MyHashMap() {
        data = new int[1000001];
        Arrays.fill(data, -1);
        

    }
    
    public void put(int key, int value) {
        data[key]=value;
    }
    
    public int get(int key) {
       if(data[key]!=-1){return data[key];}
       return -1;
    }
    
    public void remove(int key) {
       if(data[key]!=-1){
        data[key] = -1;
       }
        
    }
}

/**
 * Your MyHashMap object will be instantiated and called as such:
 * MyHashMap obj = new MyHashMap();
 * obj.put(key,value);
 * int param_2 = obj.get(key);
 * obj.remove(key);
 */