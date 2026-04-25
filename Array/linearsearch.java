package Array;

public class linearsearch {
    static void main() {
        int[] arr = {12,3,45,6,7,8,123};
        int target = 3;
        boolean flag = false; //false means target array me nhi h
        for(int i =0;i<arr.length;i++){
            if(arr[i] == target){
                flag = true; //true means target array me h
                break;
            }
        }
        if(flag==true) System.out.println("target exists in array");
        else System.out.println("target missing in array");
    }
}
