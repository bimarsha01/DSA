package com.example.NEETCODE;

import lombok.Getter;
import java.util.ArrayList;
import java.util.List;
import lombok.ToString;

public class Immutability {
    // Fixed: Added 'public' so Java can run the main method
    public static void main(String[] args) {
//        final List<String> strings = new ArrayList<>();
//
//        strings.add("this");
//        strings.add("is");
//        strings.add("an");
//        strings.add("arraylist");
//
//        System.out.println(strings);
//
//        for (String s : strings) {
//            System.out.println(s);
//        }

//        strings = new ArrayList<>();
//        now in here I cannot do this since the strings is final meaning we cannot change the reference to the object that is currently holding the other object
//        But we can absolutely do something like add or remove like that.
//
//        strings.add("this is a new arraylist");
//
//        System.out.println(strings);

//      now another example:



        List<String> myList = new ArrayList<>();
        myList.add("this is one word");
        myList.add("this is second word");

        Portfolio1 portfolio = new Portfolio1("bimarsha" , myList);

//        myList.add("this is third word");

        System.out.println(portfolio.getHoldings());

        List<String> outside = portfolio.getHoldings();

//        outside.add("this is fourth word");

        System.out.println(portfolio.getHoldings());
    }
}

final class Portfolio1 {
    private final String owner;

    // Safe if created via List.copyOf() because it's unmodifiable!
    @Getter
    private final List<String> holdings;

    List<String> mylist = new ArrayList<>();

    Portfolio1(String owner, List<String> holdings) {
        this.owner = owner;

//        now this is one of the reasons that the outside can change the internal state via this constructor so to prevent this we use
//        List.copyOf(holdings); this
        this.holdings = List.copyOf(holdings);
//        this.holdings = holdings;
    }


}