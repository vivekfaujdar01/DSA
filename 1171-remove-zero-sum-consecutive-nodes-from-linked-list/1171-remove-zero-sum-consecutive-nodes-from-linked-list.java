// Create a dummy node.
// Initialize prefix sum to 0.
// Store 0 -> dummy in the HashMap.
// Traverse the linked list and calculate the running prefix sum.
// If the prefix sum is already present, delete the nodes between the previously stored node and the current node.
// Otherwise, store the current prefix sum and node.
// Return dummy.next.

class Solution {
    public ListNode removeZeroSumSublists(ListNode head) {

        ListNode dummy = new ListNode(0);
        dummy.next = head;

        HashMap<Integer, ListNode> map = new HashMap<>();

        int sum = 0;

        ListNode curr = dummy;

        while (curr != null) {

            sum += curr.val;

            if (map.containsKey(sum)) {

                ListNode prev = map.get(sum);

                ListNode temp = prev.next;

                int prefixSum = sum;

                while (temp != curr) {

                    prefixSum += temp.val;
                    map.remove(prefixSum);
                    temp = temp.next;
                }

                prev.next = curr.next;

            }
            else {
                map.put(sum, curr);
            }

            curr = curr.next;
        }

        return dummy.next;
    }
}