package MultidimensionalArrays;

public class TransposeofMatrixforsquarematrix {
    static void main() {

            int[][] arr = {{6, 0, 2, 4,}, {2, 9, 7, 8,}, {3, 5, 7, 1,},{1,2,3,4}};
            print(arr);
            //Transpose
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<i;j++){  //j<i because j<arr.length  krne me swapping do baar hota h
                int temp =arr[i][j];
                arr[i][j] = arr[j][i];
                arr[j][i] = temp;
            }
        }
        print(arr);
    }
    public static void print(int[][] arr){
        for(int[] a : arr){
            for(int ele : a){
                System.out.print(ele+" ");
            }
            System.out.println();
        }
        System.out.println();

    }
}
