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
    public ListNode mergeKLists(ListNode[] lists) {

        PriorityQueue<ListNode> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a.val, b.val)
        );

        // Add the head of every non-empty list
        for (ListNode node : lists) {
            if (node != null) {
                pq.offer(node);
            }
        }

        ListNode dummy = new ListNode(-1);
        ListNode tail = dummy;

        while (!pq.isEmpty()) {

            // Get the node with the smallest value
            ListNode node = pq.poll();

            // Add its next node to the priority queue
            if (node.next != null) {
                pq.offer(node.next);
            }

            // Attach the smallest node to our answer
            tail.next = node;
            tail = tail.next;

            // Detach it from its original next node
            tail.next = null;
        }

        return dummy.next;
    }
}