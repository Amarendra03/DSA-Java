package Basic_Sorting;

public class selectionsortfindlargest {
    public static void print(int[] arr){
        for(int ele : arr){
            System.out.print(ele + " ");
        }
        System.out.println();
    }

    public static void main(String[] args){
        int[] arr = {5, -2, 6, 7, 2, 0, 7, 2};
        int n = arr.length;
        print(arr);

        for(int i=0;i<n;i++){
            int maxidx=i;

            for(int j=i+1;j<n;j++){
                if(arr[j]>arr[maxidx]){
                    maxidx=j;
                }
            }
            int temp=arr[i];
            arr[i]=arr[maxidx];
            arr[maxidx]=temp;
        }
        print(arr);
}}


