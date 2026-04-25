package MultidimensionalArrays;

public class Sumof2Darray {
    static void main() {
        int[][] arr={{6,0,2,4},{2,9,7,8},{3,5,7,1}};
        int sum=0;
        for(int i =0;i<arr.length;i++){
            for(int j=0;j<arr[0].length;j++){
                sum +=arr[i][j];
            }
    }
        System.out.println(sum);
}}
