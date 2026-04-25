package LinkedList;
class Node{
    int val;
    Node next;  //default value of next is null

    Node(int val){
        this.val = val;
    }
}

public class NodeofLinkedlist {
    public static void main(String[] args) {
        //10 ->20 -> 30 -> 40 -> 50
        Node a = new Node(10);   //head node
        Node b = new Node(20); 
        Node c = new Node(30); 
        Node d = new Node(40); 
        Node e = new Node(50);    //tail node

        System.out.println(a.val);
        System.out.println(a.next);

        //Connect karenge (Link krenge)
        a.next =b;
        b.next = c;
        c.next = d;
        d.next = e;
        System.out.println(a);
        System.out.println(a.next);
        System.out.println(b);
        
    }
    
}
