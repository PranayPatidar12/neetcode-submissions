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
    public ListNode reverse(ListNode head){
        ListNode prev = null;
        ListNode curr = head;
        while(curr!=null){
            ListNode temp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = temp;
        }
        return prev;
    } 

    public void reorderList(ListNode head) {
        ListNode curr = head;
        ListNode slow = head;
        ListNode fast = head;
        while(fast!=null && fast.next!=null){
            slow = slow.next;
            fast = fast.next.next;
        } 
        ListNode rev = slow.next;
        slow.next = null;
        ListNode reverseHead = reverse(rev);
        
        
        
        while(reverseHead!=null){
            ListNode temp1 = curr.next;
            ListNode temp2 = reverseHead.next;
            curr.next = reverseHead;
            reverseHead.next = temp1;
            curr = temp1;
            reverseHead = temp2;
           

        }
}
}
