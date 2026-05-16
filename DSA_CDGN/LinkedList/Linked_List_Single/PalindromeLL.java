public class PalindromeLL {
    public static boolean isPalindrome(ListNode head){
        ListNode slow=head, fast=head;
        while(fast!=null && fast.next!=null){ slow=slow.next; fast=fast.next.next; }
        ListNode secondHalf = ReverseLinkedList.reverseList(slow);
        ListNode first=head, second=secondHalf;
        while(second!=null){ if(first.val!=second.val) return false; first=first.next; second=second.next; }
        return true;
    }
}
