public class MiddleEx {
	public ListNode midlleNode(ListNode head)
	{
		ListNode slowPtr= head;
		ListNode fastPtr= head;
		
		//travel until the fast pointer eaches null or last node
		while(fastPtr!=null && fastPtr.next!=null)
		{
			//slow pointe rmoves 1 node
			slowPtr=slowPtr.next;
			//fast pointer moves 2 nodes
			fastPtr=fastPtr.next.next;
		}
		return slowPtr;
	}
	
	public void Traverse(ListNode head)
	{
		ListNode temp= head;
		while(temp!=null)
		{
			System.out.print(temp.val+" ");
			temp= temp.next;
		}
	}
	public static void main(String[] args) {
		
		ListNode l1= new ListNode(4);
		ListNode l2= new ListNode(6);
		ListNode l3= new ListNode(8);
		ListNode l4= new ListNode(10);
		
		//lnking
		l1.next=l2;
		l2.next=l3;
		l3.next=l4;
		l4.next=null;
		
		ListNode head=l1;
		MiddleEx md= new MiddleEx();
		System.out.println("traverse elements");
		md.Traverse(head);
		
		System.out.println();
		ListNode mid=md.midlleNode(head);
	System.out.println(mid.val);
		
	}
}
