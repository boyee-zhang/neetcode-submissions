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
    public void reorderList(ListNode head) {
        ListNode fast = head;
        ListNode slow = head;

        while(fast != null && fast.next != null)
        {
            fast = fast.next.next;
            slow = slow.next;
        }

        ListNode right = slow.next;

        slow.next = null;
        right = reverse(right);
        
        ListNode dummy = new ListNode(-1);
        ListNode cur = dummy;
        int count = 0;

        while(head != null && right != null)
        {
            if(count % 2 == 0)
            {
                cur.next = head;
                head = head.next;
            }
            else
            {
                cur.next = right;
                right = right.next;
            }
            
            count ++;
            cur = cur.next;
        }

        if(head != null)
        {
            cur.next = head;
        }
        
        head = dummy.next;
    }

    //split the list and reverse the right hand, and append this new list

    public ListNode reverse(ListNode node)
    {
        ListNode prev = null;

        while(node != null)
        {
            ListNode next = node.next;

            node.next = prev;

            prev = node;
            node=next;
        }

        return prev;
    }
}
