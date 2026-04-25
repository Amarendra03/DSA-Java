package MultidimensionalArrays;

public class SnakePattern {
    static void main() {
        int[][] arr={{6,0,2,4,7},{2,9,7,8,8},{3,5,7,1,9}};
        for(int i=0;i<arr.length;i++){
            if(i%2==0){
            for(int j=0;j<arr[0].length;j++){
                System.out.print(arr[i][j]+" ");
            }
            }
            else{
                for(int j=arr[0].length-1;j>=0;j--){
                    System.out.print(arr[i][j]+" ");

                }
            }


        System.out.println();
    }
}}
