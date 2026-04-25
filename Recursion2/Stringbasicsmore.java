package Recursion2;

import java.util.ArrayList;

public class Stringbasicsmore {

    static void main() {

        String s = "Kartik";
        change(s);
        System.out.println(s);

        String[] arr = {"santosh", "krish", "hemant", "preet"};

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }

        ArrayList<String> al = new ArrayList<>();

        al.add("shravan");
        al.add("umang");
        al.add("aman");
        al.add("riya");

        System.out.println(al);

        change2(al);

        System.out.println(al);
    }

    private static void change2(ArrayList<String> al) {
        al.add("viplav");
    }

    public static void change(String s) {
        s = "lavish";
    }
}