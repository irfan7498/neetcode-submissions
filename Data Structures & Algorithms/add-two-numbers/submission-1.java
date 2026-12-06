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
        while(l1 != null && l2 != null){
            int num1 = l1.val ;
            int num2 = l2.val ;

            int sum = num1 + num2 + carry;
            int num3 = sum % 10;
            carry = sum / 10;

            ListNode newNode = new ListNode(num3);

            ptr.next = newNode;
            ptr = ptr.next ;
            l1 = l1.next;
            l2 = l2.next;
        }
        
        while(l1 != null) {
            int num = l1.val;
            int sum = num + carry;
            
            int val = sum % 10;
            carry = sum / 10;
            ListNode newNode = new ListNode(val);

            ptr.next = newNode;
            ptr = ptr.next;
            l1 = l1.next;
        }
        while(l2 != null) {
            int num = l2.val;
            int sum = num + carry;
            
            int val = sum % 10;
            carry = sum / 10;
            ListNode newNode = new ListNode(val);

            ptr.next = newNode;
            ptr = ptr.next;
            l2 = l2.next;
        }
        if(l1 == null && l2 == null && carry == 1){
            ListNode newNode = new ListNode(carry);
            ptr.next = newNode;
        }
        return head.next;
    }
}
