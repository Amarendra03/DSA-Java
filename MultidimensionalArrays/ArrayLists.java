package MultidimensionalArrays;
import java.util.ArrayList;

public class ArrayLists {
    static void main() {
        ArrayList<Integer> a = new ArrayList<>();
        a.add(3);a.add(13);a.add(36);a.add(132);
        ArrayList<Integer> b = new ArrayList<>();
        b.add(13);b.add(133);b.add(136);b.add(139);
        ArrayList<Integer> c = new ArrayList<>();
        c.add(391);c.add(142);c.add(361);c.add(141);
        ArrayList<ArrayList<Integer>> arr = new ArrayList<>();
        arr.add(a);arr.add(b);arr.add(c);

        //System.out.println(arr);

        for (int i = 0; i < arr.size(); i++) {
            for (int j = 0; j < arr.get(i).size(); j++) {
                System.out.print(arr.get(i).get(j) + " ");
            }
            System.out.println();
        }
    }
//    public List<List<Integer>> generate(int n){     //Arraylist
//        List<List<Integer>> ans = new ArrayList<>();
//        for(int j=0;j<=i;j++){
//            ans.add(new ArrayList<>());
//            for(int i=0;i<n;i++){
//                if(j==0;j<=i;j++) ans.get(i).set((j,1);   //arr[i][j]  = 1
//                else{
//                int val = ans.get(i-1).get(j)+ans.get(i-1).get(j); //val = arr[i-1][j] + arr[i-1][j-1]
//                ans.get(i).set(j,val);
//
//            }
//        }
//    }
//        return ans;
}



