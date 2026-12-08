
class Solution {

    // Method to add two numbers
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {

        ListNode head = new ListNode(0);
        ListNode temp = head;

        int carry = 0;

        while (l1 != null || l2 != null) {

            int a = 0;
            int b = 0;

            // Get first linked list value
            if (l1 != null) {
                a = l1.val;
            }

            // Get second linked list value
            if (l2 != null) {
                b = l2.val;
            }

            int sum = a + b + carry;

            int digit = sum % 10;
            carry = sum / 10;

            // Create new node
            ListNode newNode = new ListNode(digit);
            temp.next = newNode;
            temp = temp.next;

            // Move linked lists forward
            if (l1 != null) {
                l1 = l1.next;
            }

            if (l2 != null) {
                l2 = l2.next;
            }
        }

        // Check remaining carry
        if (carry > 0) {
            ListNode newNode = new ListNode(carry);
            temp.next = newNode;
        }

        return head.next;
    }

    }

