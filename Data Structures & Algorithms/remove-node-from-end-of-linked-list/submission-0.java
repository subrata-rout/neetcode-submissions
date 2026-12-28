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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        if (head == null || head.next == null) return null;

        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode slow = dummy;
        ListNode fast = dummy;

        //move fast n+ 1 step ahead
        for (int i= 0; i <=n ;i++){
            fast = fast.next;
        }

        // mve both pointer until fast reaches null
        while(fast != null){
            fast= fast .next;
            slow = slow.next;
        }
        //remove the node
        slow.next =slow.next.next;
        return dummy.next;

    }
}
