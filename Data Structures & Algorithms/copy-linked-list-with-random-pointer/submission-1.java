/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        if(head == null) return null;
        Node h = new Node(head.val);
        Node prev = h;
        Node ptr = head.next;

        while(ptr != null){
            
            Node node = new Node(ptr.val);

            prev.next = node;
            prev = prev.next;
            ptr = ptr.next;

        }

        Map<Node , Node> map = new HashMap<>();
        Node oriPtr = head;
        Node cpyPtr = h;

        while(oriPtr != null){
            map.put(oriPtr, cpyPtr);
            oriPtr = oriPtr.next;
            cpyPtr = cpyPtr.next;
        }
        oriPtr = head;
        cpyPtr = h;
        while(oriPtr != null){
            cpyPtr.random = map.get(oriPtr.random);
            oriPtr = oriPtr.next;
            cpyPtr = cpyPtr.next;
        }
        
        return h;
    }
}
