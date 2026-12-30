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
        int length = 0;

        ListNode curr = head;
        while(curr!=null){
            length++;
            curr = curr.next;
        }

        int skip = length-n;
        if(skip==0){return head.next;}

        int a = 1;
        ListNode b = head;
        
        while(a<skip){
            a++;
            b = b.next;
        }
        b.next = b.next.next;
        return head;

        
    }
}