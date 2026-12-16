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
    public ListNode reverseBetween(ListNode head, int left, int right) {
        ListNode curr = head;
        ArrayList<Integer> arr = new ArrayList<>();
        while(curr!=null){
            arr.add(curr.val);
            curr = curr.next;
        }
        int l = left-1;
        int r = right-1;

        while(l<r){
            int temp = arr.get(l);
            arr.set(l,arr.get(r));
            arr.set(r,temp);

            l++;
            r--;
        }
        ListNode dummy = new ListNode(0);
        curr = dummy;

        for(int i=0;i<arr.size();i++){
            curr.next = new ListNode(arr.get(i));
            curr = curr.next;
        }

        return dummy.next;
    }
}