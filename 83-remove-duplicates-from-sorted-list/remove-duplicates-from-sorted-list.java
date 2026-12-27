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
    public ListNode deleteDuplicates(ListNode head) {
        ListNode curr = head;
        ListNode trackDup = head;

        while(trackDup != null) {
            if(curr.val == trackDup.val)
                trackDup = trackDup.next;
            else {
                curr.next = trackDup;
                curr = curr.next;
                trackDup = trackDup.next;
            }
        }
        if(curr !=null)
            curr.next = null;
        return head;
    }
}