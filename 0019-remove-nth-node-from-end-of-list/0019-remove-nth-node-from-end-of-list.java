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
          ListNode temp=head;int count=0;
          while(temp!=null){
              temp=temp.next;
              count++;
          }
          if (count==1){ head=null; return head;}
          int target=count-n;temp=head.next;
          ListNode prev=head;
          if(target==0){return head.next;}
          for(int  i=0;i<target-1;i++){
              prev=prev.next;
              temp=temp.next;



          }
          
          prev.next=temp.next;
          temp.next=null;
          return head;
      }
  }