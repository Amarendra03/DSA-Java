package Strings;

public class SubstringofString {
    static void main() {
//        String s = "Amarendra Aman";
//        System.out.println(s.substring(0,6)); // substring beginnig se jhaa tk mnn ho jayega

        String s = "gopi"; //print all substring
        for(int i =0;i<s.length();i++){
        for(int j=i;j<s.length();j++){
            System.out.print(s.substring(i,j+1)+" "); // i to j
        }
        System.out.println();

    }
}}
