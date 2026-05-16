package Queues;

public class Queue_Using_Linkedlist {
    ListNode head;
    ListNode tail;
    int size;

    public boolean isEmpty(){
        return head==null;
    }
    public int size(){
        return size;
    }
    public void enqueue(int value){
        ListNode newNode=new ListNode(value);
        if(tail==null){
            head=tail=newNode;
        }else{
            tail.next=newNode;
            tail=newNode;
        }
    }
}
