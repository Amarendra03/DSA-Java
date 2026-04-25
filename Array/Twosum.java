package Array;

public class Twosum {
    static void main() {
        int[] arr= {1,2,3,4,5};
        int  target= 3;
        boolean result= twosum(arr,target);
        System.out.print("two sum :"+result);
    }
    public static boolean twosum(int[]arr,int target){
        int n =arr.length;
        for(int i=0;i<n;i++){
            for(int j =i+1;j<n;j++){
                if(arr[i]+arr[j]==target)
                    return true;
            }
        }
        return false;



        }
    }

