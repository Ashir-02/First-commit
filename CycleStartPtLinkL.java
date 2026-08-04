public class CycleStartPtLinkL {
    
     static class ListNode{
        int val;
        ListNode next;
        ListNode(int val){
            this.val=val;
        }  
     }
     public static void main(String[] args) {
        ListNode n1= new ListNode(3);
        ListNode n2=new ListNode(2);
        ListNode n3= new ListNode(4);
        ListNode n4= new ListNode(-1);
        n1.next=n2;
        n2.next=n3;
        n3.next=n4;
        n4.next=n2;
        ListNode result=hasCycle(n1);
        System.out.println(result!=null?result.val:"no cycle");
     }
     static ListNode hasCycle(ListNode head){
         boolean Cycle=false;
        if(head==null){
           return null;
        }  
       ListNode slow= head;
       ListNode fast=head;
      while(fast!=null &&fast.next!=null){
      slow=slow.next;
      fast=fast.next.next;
      if(slow==fast){
           Cycle=true;
           break;
      }
    }
    if(!Cycle) return null;
    slow=head;
    while(slow!=fast){
        slow=slow.next;
        fast=fast.next;
    }
          return slow; 
}
}

