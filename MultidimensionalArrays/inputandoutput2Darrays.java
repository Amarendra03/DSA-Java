package MultidimensionalArrays;

public class inputandoutput2Darrays {
    static void main() {
//        int[][] arr= new int[3][4];
        int[][] arr={{6,0,2,4},{2,9,7,8},{3,5,7,1}};
       // System.out.println(arr.length+" "+arr[0].length);
        for(int i =0;i<arr.length;i++){
            for(int j=0;j<arr[0].length;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
}
//arr.length row ke length ko btata h jbki arr[0].length number of column ko btata h
