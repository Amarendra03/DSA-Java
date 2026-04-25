package Array;

public class Reverseanarray {
    static void main() {
        int[] arr={7,6,5,4,3,2,1};
        int n=arr.length;
        int i=0 , j=n-1;
        while(i<j){
            int temp=arr[i];
            arr[i] = arr[j];
            arr[j]= temp;
            i++;
            j--;
       }for(int ele : arr) System.out.print(ele+" ");

}
}

//reversing part of array important h ar wo bss kewal jaise mnn lijiyea ki bole ki kewal 5,4,3,2 ko reverse krna h baki sb aise hi rhe then reverse array ke code me kewal arr index number likh de bss ho jayega