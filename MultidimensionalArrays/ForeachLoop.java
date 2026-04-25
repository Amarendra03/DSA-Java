package MultidimensionalArrays;

public class ForeachLoop {
    static void main() {
        int[][] arr={{6,0,2,4},{2,9,7,8},{3,5,7,1}};
        for(int i=0;i<arr.length;i++){
            for(int ele: arr[i]){
                System.out.print(ele+" ");
            }
            System.out.println();

        }
    }
}
