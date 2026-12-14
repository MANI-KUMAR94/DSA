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
    public ListNode rotateRight(ListNode head, int k) {
        if(head == null){
            return head;
        }
        if(head.next == null){
            return head;
        }
        if(k == 0){
            return head;
        }
        int len = 1;
        ListNode tail = head;
        while(tail.next != null){
            tail = tail.next;
            len++;
        }
        tail.next = head;
        k = k % len;
        ListNode newtail = head;
        int steps = len-k;
        for(int i=0;i<len-k-1;i++){
            newtail = newtail.next;
        }
        ListNode newHead = newtail.next;
        newtail.next = null;
        return newHead;
    }
}