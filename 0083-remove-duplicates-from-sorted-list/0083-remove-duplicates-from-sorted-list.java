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
          HashSet<Integer> s=new LinkedHashSet<>();
          ListNode r=head;
          ListNode h2=new ListNode();
          ListNode r2=h2;
          
          while(r!=null){
              if(!s.contains(r.val)){
                  s.add(r.val);
                  r2.next=new ListNode(r.val);
                  r2=r2.next;
                  
              }
              r=r.next;
          }
          return h2.next;
      }
  }