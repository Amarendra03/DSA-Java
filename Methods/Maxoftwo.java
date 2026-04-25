package Methods;

public class Maxoftwo {
    public static int max(int a,int b,int c){
        if(a>=b && a>=c) return a;
        else return b ;
    }
    static void main() {
        System.out.println(max(4,2,9));

    }
}
