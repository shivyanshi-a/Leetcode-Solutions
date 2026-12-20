/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
class Solution {
    private ListNode head;
    private Random random;

    public Solution(ListNode head) {
        this.head = head;
        this.random = new Random();
    }

    public int getRandom() {
        int result = 0;
        int count = 1;

        ListNode curr = head;

        while (curr != null) {
            if (random.nextInt(count) == 0) {
                result = curr.val;
            }

            curr = curr.next;
            count++;
        }

        return result;
    }
}