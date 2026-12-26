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

        ListNode newHead = head;

        while(head != null && head.next != null)
        {
            ListNode temp = head.next;

            if(head.val == temp.val){
                head.next = temp.next;
            } else{
                head = head.next;
            }
        }
        
        return newHead;
    }
}