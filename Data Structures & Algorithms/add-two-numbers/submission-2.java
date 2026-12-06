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
        
        ListNode head = new ListNode();
        ListNode ptr = head;
        int carry = 0 ;
        while(l1 != null || l2 != null){
            int num1, num2;
            num1 = (l1 != null)? l1.val: 0;
            num2 = (l2 != null)? l2.val: 0;

            int sum = num1 + num2 + carry;
            int num3 = sum % 10;
            carry = sum / 10;

            ListNode newNode = new ListNode(num3);

            ptr.next = newNode;
            ptr = ptr.next ;
            if(l1 != null ) l1 = l1.next;
            if(l2 != null) l2 = l2.next;
        }
    
        if(l1 == null && l2 == null && carry == 1){
            ListNode newNode = new ListNode(carry);
            ptr.next = newNode;
        }
        return head.next;
    }
}
