class ListNode {
    int key;
    int value;
    ListNode prev;
    ListNode next;

    public ListNode(int key, int value) {
        this.key = key;
        this.value = value;
    }
}

class LRUCache {

    private int capacity;
    private HashMap<Integer, ListNode> map;

    private ListNode left;   // LRU
    private ListNode right;  // MRU

    public LRUCache(int capacity) {
        this.capacity = capacity;
        map = new HashMap<>();

        left = new ListNode(0, 0);
        right = new ListNode(0, 0);

        left.next = right;
        right.prev = left;
    }

    private void remove(ListNode node) {
        ListNode prev = node.prev;
        ListNode next = node.next;

        prev.next = next;
        next.prev = prev;
    }

    private void insert(ListNode node) {
        ListNode prev = right.prev;
        ListNode next = right;

        prev.next = node;
        node.prev = prev;

        node.next = next;
        next.prev = node;
    }

    public int get(int key) {
        if (!map.containsKey(key)) {
            return -1;
        }

        ListNode node = map.get(key);

        remove(node);
        insert(node);

        return node.value;
    }

    public void put(int key, int value) {

        if (map.containsKey(key)) {
            remove(map.get(key));
            map.remove(key);
        }

        ListNode node = new ListNode(key, value);

        map.put(key, node);
        insert(node);

        if (map.size() > capacity) {
            ListNode lru = left.next;

            remove(lru);
            map.remove(lru.key);
        }
    }
}