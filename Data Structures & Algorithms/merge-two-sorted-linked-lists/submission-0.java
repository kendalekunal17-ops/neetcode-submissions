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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        int n = 0;
        int m = 0;

        ListNode temp = list1;

        while (temp != null) {
            n++;
            temp = temp.next;
        }

        temp = list2;

        while (temp != null) {
            m++;
            temp = temp.next;
        }

        int[] arr = new int[n + m];
        int k = 0;

        while (list1 != null) {
            arr[k++] = list1.val;
            list1 = list1.next;
        }

        while (list2 != null) {
            arr[k++] = list2.val;
            list2 = list2.next;
        }
        Arrays.sort(arr);
          ListNode dummy = new ListNode(0);
        ListNode curr = dummy;

        for (int x : arr) {
            curr.next = new ListNode(x);
            curr = curr.next;
        }

        return dummy.next;

    }
}