package MultidimensionalArrays;

public class Rowwithmaxsum {
    static void main() {
        int[][] arr={{6,0,2,4},{2,9,7,8},{3,5,7,1}};
        int maxSum=Integer.MIN_VALUE;
        int row =-1;  //for row number
        for(int i=0;i<arr.length;i++){
            int sum=0;
            for(int j=0;j<arr[0].length;j++){
                sum+=arr[i][j];

            }
            if(sum>maxSum){    //for row number technique
                maxSum =sum;
                row =i;
            }
//            maxSum=Math.max(maxSum,sum);
        }
        System.out.println(row+" "+maxSum);
    }
}
