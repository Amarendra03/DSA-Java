package MultidimensionalArrays;

public class ShallowandDeepcopy {
    static void main() {
        int[][] arr = {{5,6,7,8},{1,2,4,6},{3,5,7,8}};
        int[][] brr = {{5,6,7,8},{1,2,4,6},{3,5,7,8}};
        brr[1][3]=20;
        System.out.println(arr[1][3]);
    }
}
