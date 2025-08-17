import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class SolutionTest {

    private ListNode createList(int... values) {
        if (values.length == 0) return null;
        ListNode head = new ListNode(values[0]);
        ListNode current = head;
        for (int i = 1; i < values.length; i++) {
            current.next = new ListNode(values[i]);
            current = current.next;
        }
        return head;
    }

    private String listToString(ListNode node) {
        StringBuilder sb = new StringBuilder();
        while (node != null) {
            sb.append(node.val);
            if (node.next != null) sb.append(" -> ");
            node = node.next;
        }
        return sb.toString();
    }

    @Test
    public void testAddTwoNumbers_SimpleCase() {
        // 342 + 465 = 807
        ListNode l1 = createList(2, 4, 3);
        ListNode l2 = createList(5, 6, 4);

        Solution sol = new Solution();
        ListNode result = sol.addTwoNumbers(l1, l2);

        assertNotNull(result);
        String resultStr = listToString(result);
        System.out.println("Result: " + resultStr);

        assertEquals("7 -> 0 -> 8", resultStr);
    }

    @Test
    public void testAddTwoNumbers_DifferentLengths() {
        // 999 + 1 = 1000
        ListNode l1 = createList(9, 9, 9);
        ListNode l2 = createList(1);

        Solution sol = new Solution();
        ListNode result = sol.addTwoNumbers(l1, l2);

        assertNotNull(result);
        String resultStr = listToString(result);
        System.out.println("Result: " + resultStr);

        assertEquals("0 -> 0 -> 0 -> 1", resultStr);
    }

    @Test
    public void testAddTwoNumbers_WithCarry() {
        // 5 + 5 = 10
        ListNode l1 = createList(5);
        ListNode l2 = createList(5);

        Solution sol = new Solution();
        ListNode result = sol.addTwoNumbers(l1, l2);

        assertNotNull(result);
        String resultStr = listToString(result);
        System.out.println("Result: " + resultStr);

        assertEquals("0 -> 1", resultStr);
    }
}
