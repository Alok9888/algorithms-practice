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
        if(head == null) return null;

        ListNode curr = head;
        ListNode prev = null;

        int size = 0;

        while(curr != null){
            size++; 
            curr = curr.next;
        }

        int iterations = size - n;
        int i = 0;

        curr = head;
        while(i<iterations){
            ListNode temp = curr;
            curr = curr.next;
            prev = temp;
            i++;
        }

        if(prev== null) return head.next;

        prev.next = curr.next;
        curr.next = null;
        
        return head;   
    }
}