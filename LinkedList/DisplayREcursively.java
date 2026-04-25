package LinkedList;
class Node{
    int val;
    Node next;  //default value of next is null

    Node(int val){
        this.val = val;
    }
}

public class DisplayREcursively{
    public static void displayrec(Node head){
        if(head == null) return;
        // System.out.print(head.val+" ");
        displayrec(head.next);
         System.out.print(head.val+" ");

    }
    public static void display(Node head){
        Node temp = head;
        while(temp !=null){
            System.out.print(temp.val+" ");
            temp = temp.next;  //very important line
        }
    }
    public static void main(String[] args) {
        //10 ->20 -> 30 -> 40 -> 50
        Node a = new Node(10);   //head node
        Node b = new Node(20); 
        Node c = new Node(30); 
        Node d = new Node(40); 
        Node e = new Node(50); 
        Node f = new Node(5);


        a.next =b;
        b.next = c;
        c.next = d;
        d.next = e;
        e.next=  f;
       // display(a);
       displayrec(a);
    // Node n = null;  //output is nullpointer exception which is blunder hmlogo ko bach ke rhna h 
    // System.out.println(n.val);
    // System.out.println(n.next);

}}
    