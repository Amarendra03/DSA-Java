package Array;

public class secondmaximumelement {
    static void main() {
        int[] arr={10,20,30,40,50};
        int max=Integer.MIN_VALUE;
        int smax=Integer.MIN_VALUE;
        for(int i =0;i<arr.length;i++){
            if(arr[i]>max) max=arr[i];
        }
        //calculate second max
        for(int i=0;i<arr.length;i++){
            if(arr[i]>smax && arr[i]!=max) smax = arr[i];
        }
        System.out.println(max);
        System.out.println(smax);
    }

}
