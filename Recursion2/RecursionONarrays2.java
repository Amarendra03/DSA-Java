package Recursion2;

public class RecursionONarrays2 {
    //from last to first  method 1
    static void main() {
        int[] arr = {5,3,7,12,76,9,34,5};
        int n=arr.length;
        recprint(arr,n-1);
    }
    public static void recprint(int[] arr,int idx){
        if(idx<0) return;
        System.out.print(arr[idx]+" ");
        recprint(arr,idx-1);
    }
}
