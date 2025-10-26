package org.example;

import java.util.ArrayList;

public class App {
  public static void main(String[] args) {

    // Create objects
    FuzzyListGenerator generator = new FuzzyListGenerator();

    ArrayList<Fuzzy> sortedFuzzies = generator.sortedRainbowFuzzies();
    ArrayList<Fuzzy> randomFuzzies = generator.randomizedRainbowFuzzies();

    System.out.println("Starting Search\n");

    // Linear search
    int testOne = FuzzyFinder.linearFindIndexByColor(sortedFuzzies, "gold");
    int testThree = FuzzyFinder.linearFindIndexByColor(randomFuzzies, "gold");

    // Binary search
    int testTwo = FuzzyFinder.binaryFindIndexByColor(sortedFuzzies, "gold");
    int testFour = FuzzyFinder.binaryFindIndexByColor(randomFuzzies, "gold");

    //Print Results
    System.out.println("Printing Out Results\n");
    System.out.println("Linear search for gold fuzzy in sorted list: " + (testOne >= 0 ? testOne : "not found"));
    System.out.println("Binary search for gold fuzzy in sorted list: " + (testTwo >= 0 ? testTwo : "not found"));
    System.out.println("Linear search for gold fuzzy in random list: " + (testThree >= 0 ? testThree : "not found"));
    System.out.println("Binary search for gold fuzzy in random list: " + (testFour >= 0 ? testFour : "not found"));
  }
}
