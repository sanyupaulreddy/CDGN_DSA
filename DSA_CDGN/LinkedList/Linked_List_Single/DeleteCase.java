
public class DeleteCase {
                //delete at begin
	public ListNode deleteBegin(ListNode head)
	{
		head =head.next; //move next position
		return head; //returns the new head
	}
	//delete at mid 
	public ListNode deletemid(ListNode head,int position)
	{
		ListNode ptr=head;
		//move to previous to node to deleted node
		for(int i=1;i<position-1;i++)
		{
			ptr=ptr.next; //
		}
		ListNode nodetoDelete= ptr.next; //get the node to delete
		ListNode nextNode=nodetoDelete.next;//get the address of next node from dlt 
		ptr.next=nextNode;//point the next of the node
		return head; //returns original head
	}
	//delete at end
	public ListNode deleteEnd(ListNode head)
	{
		ListNode ptr= head;
		//go to the last second node
		while(ptr.next.next!=null)
		{
			ptr=ptr.next;
		}
		ptr.next=null; //point to last node is null 
		return head;   //return original head
	}
	//traverse
	public void traversing(ListNode head)
	{
		ListNode temp= head;
		while(temp!=null)
		{
			System.out.print(temp.val+" ");
			temp=temp.next;
		}
	}
	public static void main(String[] args) {
		//creating nodes
		ListNode l1= new ListNode(73);
		ListNode l2= new ListNode(18);
		ListNode l3= new ListNode(93);
		ListNode l4= new ListNode(37);
		ListNode l5= new ListNode(84);
		ListNode l6= new ListNode(62);
		
		//linking nodes
		l1.next=l2;
		l2.next=l3;
		l3.next=l4;
		l4.next=l5;
		l5.next=l6;
		l6.next=null;
		
		ListNode head=l1;
		DeleteCase dc= new DeleteCase();
		//traversing elements before delete
		System.out.println("travese before delete");
		dc.traversing(head);
		
		//delete at begining
		head=dc.deleteBegin(head);
		System.out.println();
		System.out.println("after delete begining");
		dc.traversing(head);
		
		//delete mid 
		dc.deletemid(head, 3);
		System.out.println();
		System.out.println("after delete mid");
		dc.traversing(head);
		
		//delete at end
		dc.deleteEnd(head);
		System.out.println();
		System.out.println("after delete end");
		dc.traversing(head);
	}
}
