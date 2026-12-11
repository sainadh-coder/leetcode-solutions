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
    public int[] nextLargerNodes(ListNode head) {
        int n = 0;
        ListNode temp = head;
        while (temp != null) {
            n++;
            temp = temp.next;
        }
        int[] ans = new int[n];
        ListNode curr = head;
        int i = 0;
        while (curr != null) {
            ListNode check = curr.next;
            while (check != null) {

                if (check.val > curr.val) {
                    ans[i] = check.val;
                    break;
                }

                check = check.next;
            }
            i++;
            curr = curr.next;
        }
        return ans;
    }
}