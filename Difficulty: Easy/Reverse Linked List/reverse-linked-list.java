/* Structure of Linked List Node
class Node {
    int data;
    Node next;

    Node(int x) {
        data = x;
        next = null;
    }
}
*/

class Solution {
    Node reverseList(Node head) {
    Node cur=head;
    Node temp=head.next;
    Node prev=null;
    while(cur!=null)
    {
        temp=cur.next;
        cur.next=prev;
        prev=cur;
        cur=temp;
        
    }
    return prev;
    }
}