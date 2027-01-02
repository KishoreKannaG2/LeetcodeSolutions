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
    public int getDecimalValue(ListNode head) {
        ListNode k=head;
        int sum=0;

        while(k!=null ){
            sum*=2;
            if(k.val==1)
            sum+=1;
            k=k.next;
        }
        return sum;
    }
}