public class InsertCase {
	public ListNode insertbeg(ListNode head,int valToInsert)
	{
		//create node to insert 
		ListNode newnode=new ListNode(valToInsert);
		//assign the next of this node to head
		newnode.next=head;
		//point the head of the list to this new node 
		head=newnode;
		return head;
	}
	public ListNode insertMid(ListNode head,int valToInsert,int position)
	{
		//create a  node to insert 
		ListNode newNode= new ListNode(valToInsert);
		
		//move to the position
		ListNode ptr= head;
		for(int i=1;i<position;i++)
		{
			ptr=ptr.next;
		}
		//insert the node
		newNode.next=ptr.next;
		ptr.next=newNode;
		return head;
	}
	
	public ListNode insertEnd(ListNode head,int valToInsert)
	{
		//create to insert value
		ListNode newNode= new ListNode(valToInsert);
		//goto end of the list
		ListNode ptr= head;
		while(ptr.next!=null)
		{
			ptr=ptr.next;
		}
		//assign the newnode at the end of the node
		ptr.next=newNode;
		return head; //returns the original head
	}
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
				ListNode l1= new ListNode(89);
				ListNode l2= new ListNode(28);
				ListNode l3= new ListNode(64);
				ListNode l4= new ListNode(29);
				//link
				l1.next=l2;
				l2.next=l3;
				l3.next=l4;
				l4.next=null;
				ListNode head=l1;
				
				InsertCase ic= new InsertCase();
				System.out.println("before insertion");
				ic.traversing(head);
				
			head=ic.insertbeg(head, 11);
			System.out.println();
			System.out.println("insert at begening");
			ic.traversing(head);
			
			ic.insertMid(head, 33, 3);
			System.out.println();
			System.out.println("insert at middle");
			ic.traversing(head);
			
			ic.insertEnd(head, 66);
			System.out.println();
			System.out.println("insert at ending");
			ic.traversing(head);
			
	}
}
