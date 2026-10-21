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
    public void reorderList(ListNode head) {
        if (head == null) return;
        
        ArrayList<ListNode> list = LL2List(head);
        int start = 0, end = list.size() - 1;
        ListNode temp = null; 
        
        while (start <= end) {
            if (start == 0) temp = list.get(start); 
            else {
                temp.next = list.get(start);
                temp = temp.next;
            } 
            start++;
            
            if (start > end) break;

            temp.next = list.get(end);
            end--;
            temp = temp.next;
        } 
    
        if (temp != null) temp.next = null;
    }
    
    private ArrayList<ListNode> LL2List(ListNode node) {
        ArrayList<ListNode> list = new ArrayList<>();
        while (node != null) {
            list.add(node);
            node = node.next;
        }
        return list;
    }
}

