package Strings;

public class stringtocharArray {
    static void main() {
        String s = "raghav";
        char[] arr = s.toCharArray();
        for(char ch : arr){
            System.out.println(ch);
        }

        //issTareeke ko hm camel case khte h (jisme starting ke word capital fir small then dusra word start hote hi capital
        //is way ko pascalcasekehte h
    }
}
