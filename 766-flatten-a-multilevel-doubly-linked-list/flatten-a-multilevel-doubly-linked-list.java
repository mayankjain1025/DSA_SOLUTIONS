/*
// Definition for a Node.
class Node {
    public int val;
    public Node prev;
    public Node next;
    public Node child;
};
*/

class Solution {
    public Node flatten(Node head) {
        if (head == null) return null;

        Node curr = head;
        
        while (curr != null) {
            Node next = curr.next;

            if (curr.child != null) {
                // Recursively flatten the child list
                Node flattenedChild = flatten(curr.child);
                
                // Connect current node to the flattened child
                curr.next = flattenedChild;
                flattenedChild.prev = curr;
                
                // If there was a next node, connect the end of the child list to it
                if (next != null) {
                    // Find the tail of the flattened child list
                    Node tail = flattenedChild;
                    while (tail.next != null) {
                        tail = tail.next;
                    }
                    tail.next = next;
                    next.prev = tail;
                }
                
                // Clear the child pointer
                curr.child = null;
            }
            
            curr = next;
        }
        
        return head;
    }
}
