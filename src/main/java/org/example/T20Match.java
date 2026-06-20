package org.example;

public class T20Match implements MatchType{

    @Override
    public int noOfOvers() {
        return 20;
    }

    @Override
    public int noOfBowlers() {
        return 5;
    }
}
