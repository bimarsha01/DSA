package com.example.NEETCODE;

public class StringPool {
    static void main(String[] args) {
        String a = "java";
        String b = "ja" + "va";
        String c = "ja";
        String d = c + "va";

        System.out.println(a==b);
        System.out.println(a==d);
        System.out.println(a.equals(d));

    }
}
