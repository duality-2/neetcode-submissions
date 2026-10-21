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
        ListNode head = null;
        ListNode temp = head;
        ArrayList<Integer> list1 = llToList(l1);
        ArrayList<Integer> list2 = llToList(l2);

        int m = list1.size();
        int n = list2.size();
        if(m > n) {
            for(int i = n+1; i <= m; i++) {
                list2.add(0);
            }
        } else if(m < n) {
            for(int i = m+1; i <= n; i++) {
                list1.add(0);
            }
        }
        int carry = 0;
        for(int i = 0; i < list1.size(); i++) {
            int sum = list1.get(i) + list2.get(i) + carry;
            carry = sum / 10;
            ListNode node = new ListNode(sum, null);
            node.val = sum % 10;

            if(head == null) {
                head = node;
                temp = node;
            } else {
                temp.next = node;
                temp = node;
            }
        }
        if(carry > 0) temp.next = new ListNode(carry);
        return head;

    }
    private ArrayList<Integer> llToList(ListNode head) {
        ArrayList<Integer> list = new ArrayList<>();
        ListNode temp = head;
        while(temp != null) {
            list.add(temp.val);
            temp = temp.next;
        }
        return list;
    }
   
}
