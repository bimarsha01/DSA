package com.example.NEETCODE;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class TraditionalTryWithResource {
    static void main(String[] args) throws IOException {
        BufferedReader r = null;
        try {
            r = new BufferedReader(new FileReader("data.txt"));
            System.out.println( r.readLine());
        } catch (IOException e) {
            System.out.println("io");
            e.printStackTrace();
        } finally {
            r.close();
        }
    }
}
