public class RotateLL {
    public static ListNode rotateRight(ListNode head,int k){
        if(head==null || head.next==null || k==0) return head;
        ListNode tail=head; int n=1;
        while(tail.next!=null){ tail=tail.next; n++; }
        tail.next=head; // make circular
        k=n-k%n;
        for(int i=0;i<k;i++) tail=tail.next;
        head=tail.next; tail.next=null;
        return head;
    }
}
