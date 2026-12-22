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
        if(head==null || head.next==null) return ;
        ListNode firstHalf=head;

        ListNode middle=Middle(head);
        ListNode secondHalf=middle.next;
        middle.next=null;
        secondHalf=reverseList(secondHalf);
        
        while(secondHalf!=null){
           ListNode temp1=firstHalf.next;
           ListNode temp2=secondHalf.next;

           firstHalf.next=secondHalf;
           secondHalf.next=temp1;

           firstHalf=temp1;
           secondHalf=temp2;


        }


        
    }

    public ListNode Middle(ListNode head){
        ListNode fast=head.next;
        ListNode slow=head;

        while(fast!=null && fast.next!=null){
            fast=fast.next.next;
            slow=slow.next;
        }

        return slow;
    }

    public ListNode reverseList(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;
        
        while (curr != null) {
            ListNode nextTemp = curr.next; 
            curr.next = prev;             
            prev = curr;                   
            curr = nextTemp;               
        }
        
        return prev; 
    }
}