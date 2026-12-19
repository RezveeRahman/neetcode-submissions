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
 * @author: Rezvee Rahman
 * @date:   12/07/2026
 *
 * @details: merging two lists together. Java is a pain to work with sometimes.
 *
 */
class Solution {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode result;
        ListNode resultNxtPtr;

        result = new ListNode();
        resultNxtPtr = result;

        while (list1 != null || list2 != null) {
            if (list1 != null && list2 != null) {
                if (list1.val > list2.val) {
                    resultNxtPtr.next = new ListNode(list2.val);
                    resultNxtPtr = resultNxtPtr.next;
                    list2 = list2.next;
                } else if (list1.val < list2.val) {
                    resultNxtPtr.next = new ListNode(list1.val);
                    resultNxtPtr = resultNxtPtr.next;
                    list1 = list1.next;
                } else {
                    resultNxtPtr.next = new ListNode(list1.val);
                    resultNxtPtr = resultNxtPtr.next;
                    list1 = list1.next;
                    resultNxtPtr.next = new ListNode(list2.val);
                    resultNxtPtr = resultNxtPtr.next;
                    list2 = list2.next;
                }
            } else if (list1 == null) {
                resultNxtPtr.next = new ListNode(list2.val);
                resultNxtPtr = resultNxtPtr.next;
                list2 = list2.next;
            } else {
                resultNxtPtr.next = new ListNode(list1.val);
                resultNxtPtr = resultNxtPtr.next;
                list1 = list1.next;
            }
        }

        /* Hack job */
        result = result.next; 

        return (result);
    }
}