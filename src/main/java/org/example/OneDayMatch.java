package org.example;

public class OneDayMatch implements MatchType{
    @Override
    public int noOfOvers() {
        return 50;
    }

    @Override
    public int noOfBowlers() {
        return 10;
    }
}
