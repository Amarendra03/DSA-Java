package Array;
import java.util.*;

public class Arraylistsinjavabasics {
    static void main() {
        ArrayList<Integer> arr= new ArrayList<>(); // ye arraylist ka syntax h
        arr.add(25);  //yha pe arraylist me .add ka mtlb hotah piche se add krna
        arr.add(21);
        arr.add(22);
        arr.add(28);
        arr.add(31);

        System.out.println(arr.get(2));  //arr[2] likhne ka tarika arrylist me ,// not traversing the array by ourselves
        arr.set(3,50); //arr[3]=50

        System.out.println(arr);
        int n =arr.size(); //arr.length ke jgh pe arraylist me ye use hota h
        for(int i =0;i<n;i++ ){
            System.out.print(arr.get(i)+" ");
        }
        for(int ele : arr){
            System.out.print(ele+" ");
        }
        //25,21,22,50,31
        arr.add(78);
        arr.add(1,100);
        System.out.println(arr);

        int i =0 ,j=arr.size()-1;
        while(i<j){
            int temp = arr.get(i);
            arr.set(i,arr.get(j));
            arr.set(j,temp);
            i++;
            j--;
        }





        //collections in arraylist
        Collections.reverse(arr);
        System.out.println(arr);



    }
}
