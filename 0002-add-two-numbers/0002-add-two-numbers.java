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
    public ListNode addTwoNumbers(ListNode l1,ListNode l2){
        ListNode listNode = new ListNode();
        ListNode dummy = listNode;
        int carry= 0;
        while(l1 != null || l2 != null){
            ListNode temp = new ListNode();
            int x;
            if(l1==null){
                x = l2.val + carry;
                l2 = l2.next;

            } else if (l2 == null) {
                x = l1.val + carry;
                l1 = l1.next;

            } else {
                x = l1.val + l2.val + carry;
                l1 = l1.next;
                l2 = l2.next;
            }

            temp.val = x%10;
            carry = x/10;
            temp.next = null;
            dummy.next = temp;
            dummy= temp;

        }
        if(carry!= 0){
            dummy.next = new ListNode(carry,null);
        }
        listNode = listNode.next;
        return listNode;
    }
}