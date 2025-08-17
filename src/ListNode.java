public class ListNode {
    int val;
    ListNode next;

    ListNode() {
    }

    ListNode(int val) {
        this.val = val;
    }

    ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }
}

class Solution {
    public ListNode addTwoNumbers(ListNode first, ListNode second) {
        ListNode currentNode = new ListNode();
        ListNode dummy = currentNode;
        int remain = 0;
        while (first != null || second != null || remain > 0) {
            int res;
            if (first != null && second != null) {
                res = first.val + second.val + remain;
                currentNode.next = first; currentNode = currentNode.next;
                remain = res / 10; res = res % 10;
                currentNode.val = res;
                first = first.next; second = second.next;
            } else if (first != null) {
                res = first.val + remain;
                currentNode.next = first; currentNode = currentNode.next;
                remain = res / 10; res = res % 10;
                currentNode.val = res;
                first = first.next;
            } else if (second != null) {
                res = second.val + remain;
                currentNode.next = second; currentNode = currentNode.next;
                remain = res / 10; res = res % 10;
                currentNode.val = res;
                second = second.next;
            } else {
                currentNode.next = new ListNode();
                currentNode = currentNode.next;
                currentNode.val = remain % 10;
                remain = remain / 10;
            }
        }
        return dummy.next;
    }
}