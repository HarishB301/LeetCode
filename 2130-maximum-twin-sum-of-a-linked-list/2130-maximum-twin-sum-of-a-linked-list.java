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
    public int pairSum(ListNode head) {
        if(head==null) return 0;
        if(head.next==null) return head.val;
        if(head.next.next==null) return head.val+head.next.val;
        ListNode node =head;
        ListNode middle = FindMiddle(node);
        ListNode reverse = Reverse(middle);
        int max= Integer.MIN_VALUE;
        while(reverse!=null){
            max=Math.max(max,head.val+reverse.val);
            reverse=reverse.next;
            head=head.next;
        }
        return max;
        
    }

    public ListNode FindMiddle(ListNode head){
        ListNode slow=head;
        ListNode fast=head;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        // if(fast==null) slow=slow.next;
        return slow;
    }

    public ListNode Reverse(ListNode middle){
        ListNode pre=null;
        ListNode cur=middle;
        ListNode next=null;
        while(cur!=null){
            next=cur.next;
            cur.next=pre;
            pre=cur;
            cur=next;
        }
        return pre;
    }
}