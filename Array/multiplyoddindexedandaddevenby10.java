package Array;

public class multiplyoddindexedandaddevenby10 {
    static void main() {
        int[] arr={3,7,3,-7,8};
        print (arr);
        for(int i =0;i<arr.length;i++){
            if(i % 2==1) arr[i] *=2;
            else arr[i] +=10;


        }
        print(arr);
    }
    public static void print(int[] arr){
        for(int i =0;i<arr.length;i++){
        System.out.print(arr[i]+" ");}
    }

}
