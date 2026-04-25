package Recursion;

public class Functioncallingitself1 {
    static void main() {
        ajay(1);  //yha ajay 1 se suru krega

    }

    static void ajay(int n ) {  //yha pe hm khud variable n liye h taki loop infinite n chle
        if(n==10) return;  //yha n ka mtlb 10 tk jake loop khtm
        System.out.println("priya");
        ajay(n+1);   // ar 11 tk jayega
    }
}
