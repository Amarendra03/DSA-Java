package Strings;

public class s1equalss2 {
    static void main() {
        String s1= new String("raghav"); //dekho hm yha pe ye smjh skte h ki yha pe string apna location alg alg ke wjh se false de rha h
        String s2= new String("raghav");
       // System.out.println(s1==s2);
        System.out.println(s1.equals(s2)); //false

        String s4="raghav";  //ye to same ho rha h kyuki s4 ar s3 dono ek hi string ko point kr rhe h
        String s3="raghav";
        System.out.println(s3==s4);


    }
}
