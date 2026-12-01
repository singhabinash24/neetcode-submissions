/*
// Definition for a Node.
class Node {
    int val;
    Nod next;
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
        if(head == null) {
            return null;
        }

        Map<Node, Node> map = new HashMap<>();

        Node newHead = new Node(head.val);
        // newHead.next = head.next;
        map.put(head, newHead);

        Node curr = head.next;
        while(curr != null) {
            Node temp = new Node(curr.val);
            // temp.next = curr.next;
            map.put(curr, temp);
            curr = curr.next;
        }
        //set random pointer
        curr = head;
        while(curr != null) {
            Node temp = map.get(curr);
            temp.next = map.get(curr.next);
            temp.random = map.get(curr.random);
            curr = curr.next;
        }
        return newHead;
    }
}
