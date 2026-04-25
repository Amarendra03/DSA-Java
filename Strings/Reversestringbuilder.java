package Strings;

public class Reversestringbuilder {
    static void main() {
        String s="Devesh";
        StringBuilder sb= new StringBuilder(s);
        //sb.append("jain");
      //  sb.reverse();    //direct formulae for reverse
        sb.deleteCharAt(1);  //delete the index
        sb.insert(1,'e');  //add element
        sb.delete(3,6);  //delete index form there to there
//        int i =0,j=sb.length()-1;  //algorithm behind the reverse for string reverse
//        while(i<j) {
//            char temp1 = sb.charAt(i);
//            char temp2 = sb.charAt(j);
//            sb.setCharAt(i, temp2);
//            sb.setCharAt(j, temp1);
//            i++;
//            j--;

        System.out.println(sb);
    }
}
