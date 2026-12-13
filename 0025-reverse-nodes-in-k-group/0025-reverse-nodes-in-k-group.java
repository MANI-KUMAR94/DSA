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
    public ListNode reverseKGroup(ListNode head, int k) {
        if(head == null || k <= 1){
            return head;
        }
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode grouppre = dummy;
        while(true){
            ListNode kth = grouppre;
            for(int i=0;i<k && kth != null;i++){
                kth = kth.next;
            }
            if(kth == null){
                break;
            }
            //store next group
            ListNode groupnext = kth.next;
            //intilize pre and curr element
            ListNode pre = groupnext;
            ListNode curr = grouppre.next;
            while(curr != groupnext){
                ListNode nextNode = curr.next;
                curr.next = pre;
                pre = curr;
                curr = nextNode;
            }
            ListNode temp = grouppre.next;
            grouppre.next = kth;
            grouppre = temp;
        }
        return dummy.next;
    }
}