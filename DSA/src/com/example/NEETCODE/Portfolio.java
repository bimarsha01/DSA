package com.example.NEETCODE;

import lombok.Getter;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class Portfolio {
    private final String owner;
    @Getter
    private final List<String> holdings;


    public Portfolio(String owner, List<String> holdings) {
        this.owner = owner;
        this.holdings = holdings;
    }

    public static void main(String[] args) {

        List<String> holdings = new ArrayList<>();
        holdings.add("AAPL");
        holdings.add("GOOG");
        holdings.add("MSFT");

        Portfolio portfolio = new Portfolio("Bimarsha", holdings);

    }
}
