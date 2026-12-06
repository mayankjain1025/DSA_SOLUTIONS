class MyLinkedList {
    private static class Node {
        int val;
        Node next;
        Node(int val) { this.val = val; }
    }

    private Node head;
    // private final Node tail;
    private int size;

    public MyLinkedList() {
        this.head = null;
        // this.tail = null;
        this.size = 0;
    }
    public boolean isEmpty(){
        return head==null;
    }
    
    public int get(int index) {
        if (index < 0 || index >= size) {
            return -1;
        }
        Node cur=head;
        for(int i=0; i<index;i++){
            cur = cur.next;
        }
        return cur.val;
    }
    
    public void addAtHead(int val) {
        Node n= new Node (val);
        n.next = head;
        head =n;
        size++;
    }
    public void addAtTail(int val) {
        Node n = new Node(val);
        if(head== null){
            head = n; size++; return;
        }
        Node cur =head;
        while(cur.next !=null){
            cur = cur.next;
            
        }
        cur.next = n;
            size++;
    }
    
    public void addAtIndex(int index, int val) {
        if (index < 0 || index > size) {
            return;
        }
        if (index == 0) { addAtHead(val); return; }
        Node prev = head;
        for (int i = 0; i < index - 1; i++){
            prev = prev.next;
        }
        Node n = new Node(val);
        n.next = prev.next;
        prev.next = n;
        size++;
    }
    
    public void deleteAtIndex(int index) {
        if (index < 0 || index >= size) {
            return;
        }
        if (index == 0) {
            head = head.next;
            size--;
            return;
        }
        Node cur = head;
        for (int i = 0; i < index - 1; i++) {
            cur = cur.next;
        }
        cur.next = cur.next.next;
        size--;
    }
}

/**
 * Your MyLinkedList object will be instantiated and called as such:
 * MyLinkedList obj = new MyLinkedList();
 * int param_1 = obj.get(index);
 * obj.addAtHead(val);
 * obj.addAtTail(val);
 * obj.addAtIndex(index,val);
 * obj.deleteAtIndex(index);
 */