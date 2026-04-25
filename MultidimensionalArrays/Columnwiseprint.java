package MultidimensionalArrays;

public class Columnwiseprint {
    static void main() {
        int[][] arr = {{6, 0, 2, 4}, {2, 9, 7, 8}, {3, 5, 7, 1}};
//        for (int j = 0; j < arr[0].length; j++) {
//            for (int i = 0; i < arr.length; i++) {
//                System.out.print(arr[i][j] + " ");
//            }
//            System.out.println();
//        }

        //for row wise printing
        for (int i = 0; i < arr.length; i++) {  //i  --> 0 to 2
            for (int j = 0; j < arr.length; j++) {  // j --> 0 to 4
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }

    }
}
