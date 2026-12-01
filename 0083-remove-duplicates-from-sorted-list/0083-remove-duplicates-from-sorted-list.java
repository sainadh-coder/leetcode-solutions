import java.util.TreeSet;
class Solution {
    public ListNode deleteDuplicates(ListNode head) {
        if (head == null) {
            return null;
        }
        TreeSet<Integer> s = new TreeSet<>();
        ListNode curr = head;
        while (curr != null) {
            s.add(curr.val);
            curr = curr.next;
        }
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        for (int num : s) {
            tail.next = new ListNode(num);
            tail = tail.next;
        }
        return dummy.next;
    }
}