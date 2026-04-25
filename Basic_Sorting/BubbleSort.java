package Basic_Sorting;

public class BubbleSort {
    public static void print(int[] arr) {
        for (int ele : arr) {
            System.out.print(ele + " ");
        }
        System.out.println();
    }

    static void main() {
        int[] arr = {5, -2, 6, 7, 2, 0, 7, 2};
        int n = arr.length;
        print(arr);
//        for(int i =0;i<n-1;i++) {
//            for (int j = 0; j < n-1-i; j++) {
//                if (arr[j] > arr[j + 1]) {
//                    int temp = arr[j];
//                    arr[j] = arr[i + 1];  //avg case h ye
//                    arr[j + 1] = temp;
//                }
//            }
//        }
//        print(arr);
//    }
//}
//        //Bubble sort optimised
        for (int i = 0; i < n - 1; i++) {   //(n-1) passes
            int swaps = 0;
            for (int j = 0; j < n - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp =arr[j];
                    arr[j] = arr[j + 1];     //bestcase ye h
                    arr[j + 1] = temp;
                    swaps++;
                }
            }
            if(swaps==0) break;
        }
        print(arr);
    }
}

