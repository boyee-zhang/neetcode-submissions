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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        

        ListNode dummy = new ListNode(-1);
        ListNode cur = dummy;

        int carry = 0;

        while(l1 != null || l2 != null || carry != 0)
        {
            int count = 0;

            if(l1 != null)
            {
                count += l1.val;    
            }
            if(l2 != null)
            {
                count += l2.val;
            }

            count += carry;

            cur.next = new ListNode(count % 10);
            carry = count / 10;

            cur = cur.next;
      
            if(l1 != null) l1 = l1.next;
            if(l2 != null) l2 = l2.next;
            // System.out.println(cur.val);
        }

        
        return (dummy.next);
    }

}
