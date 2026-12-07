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

/**
 * A classic solution by the great Rezvee
 * ;p , at this point I'm just boosting
 * my ego.
 */
class Solution {
    public ListNode reverseList(ListNode head) {       
        if (head == null) {
            /** 
             * NeetCode doesn't recognize the empty 
             * constructor... So by default you would
             * output [0] instead of []. Must be some
             * backend issue.
             */
        } else {
            ListNode reversedList   = new ListNode(head.val);
            ListNode nextValue      = null;
            nextValue = head.next;
            while (nextValue != null) {
                reversedList = new ListNode(nextValue.val, reversedList);
                nextValue = nextValue.next;
            }
            return (reversedList);
        }
        return (null);
    }
}