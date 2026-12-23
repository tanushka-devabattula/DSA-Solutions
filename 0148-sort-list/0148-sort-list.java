/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode sortList(ListNode head) {
        if(head==null || head.next==null)
        return head;
        
        ListNode slow=head;
        ListNode fast=head.next;
        while(fast!=null && fast.next!=null)
        {
            fast=fast.next.next;
            slow=slow.next;
        }
        ListNode mid=slow.next;
        slow.next=null;

        ListNode left=sortList(head);
        ListNode right=sortList(mid);

        ListNode dummy = new ListNode(0);

        ListNode prev=dummy;
        while(left!=null && right!=null)
        {
            if(left.val<=right.val)
            {
                prev.next=left;
                left=left.next;
              
            }
            else 
            {
                prev.next=right;
                right=right.next;
                
            }
              prev=prev.next;
        }

       if(left!=null)
       prev.next=left;
       else 
       prev.next=right;

        return dummy.next;

    }
}