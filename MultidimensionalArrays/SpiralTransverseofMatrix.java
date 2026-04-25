//package MultidimensionalArrays;
//import java.util.*;
//
//public class SpiralTransverseofMatrix {
//    static void main() {
//
//    }

//    public ArrayList<Integer> spirallyTransverse(int[][] arr) {
//        ArrayList<Integer> ans = new ArrayList<>();
//        int m = arr.length, n = arr[0].length;
//        int firstrow = 0, lastrow = n - 1, firstcol = 0, lastcol = n - 1;
//        while (firstrow <= lastrow && firstcol <= lastcol) {
//            //right
//            for (int j = firstcol; j <= lastcol; j++) {
//                ans.add(arr[firstrow][j]);
//                firstrow++;
//                if(firstrow>lastrow  || firstcol>lastcol) break;
//                //down
//                for (int i = firstrow; i <= lastrow; i++) {
//                    ans.add([i][lastcol]);
//                    lastcol--;
//                    //left
//                    if(firstrow>lastrow  || firstcol>lastcol) break;
//
//                    for (int j = lastcol; j <= firstcol; j--) {
//                        ans.add(arr[lastrow][j]);
//                        lastrow--;
//                        //up
//                        if(firstrow>lastrow  || firstcol>lastcol) break;
//                        for (int i = lastrow; i >= firstrow; i++) {
//                            ans.add(arr[i][firstcol]);
//                            firstcol--;
//                        }
//
//
//                        return ans;
//
//                    }
//                }
//            }
//        }
//    }
//}