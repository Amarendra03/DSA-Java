package Strings; //only for lower case not for upper case.

public class countnumberofvowels {
    static void main() {
        String s="a e i o u";
       // System.out.print(str);
        int count=0;
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(ch=='a'|| ch=='e' || ch=='i' || ch=='o' || ch=='u')
                count++;
        }
        System.out.println(count);
    }

}
