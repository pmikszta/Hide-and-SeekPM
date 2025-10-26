package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class FuzzyFinderTest {

    private FuzzyListGenerator generator;
    private ArrayList<Fuzzy> sortedFuzzies;
    private ArrayList<Fuzzy> randomFuzzies;

    @BeforeEach
    void setUp() {
        generator = new FuzzyListGenerator(3); // smaller list
        sortedFuzzies = generator.sortedRainbowFuzzies();
        randomFuzzies = generator.randomizedRainbowFuzzies();
    }

    //normal Search Linear
    @Test
    void testLinearFindIndexByColor_foundSorted() {
        int index = FuzzyFinder.linearFindIndexByColor(sortedFuzzies, "gold");
        assertTrue(index >= 0 && index < sortedFuzzies.size());
        assertEquals("gold", sortedFuzzies.get(index).color);
    }

    //search for a different colors to see if it still works
    @Test
    void testLinearFindIndexByColor_foundRed() {
        int index = FuzzyFinder.linearFindIndexByColor(randomFuzzies, "red");
        assertTrue(index >= 0 && index < randomFuzzies.size());
        assertEquals("red", randomFuzzies.get(index).color);
    }

    //weird color not in list
    @Test
    void testLinearFindIndexByColor_notFound() {
        int index = FuzzyFinder.linearFindIndexByColor(sortedFuzzies, "pink");
        assertEquals(-1, index);
    }

     //Normal Search Binary
    @Test
    void testBinaryFindIndexByColor_found() {
        int index = FuzzyFinder.binaryFindIndexByColor(sortedFuzzies, "gold");
        assertTrue(index >= 0 && index < sortedFuzzies.size());
        assertEquals("gold", sortedFuzzies.get(index).color);
    }

    //search for a different colors to see if it still works
    @Test
    void testBinaryFindIndexByColor_foundRed() {
        int index = FuzzyFinder.binaryFindIndexByColor(sortedFuzzies, "red");
        assertTrue(index >= 0 && index < sortedFuzzies.size());
        assertEquals("red", sortedFuzzies.get(index).color);
    }
    //weird color not in list
    @Test
    void testBinaryFindIndexByColor_notFound() {
        int index = FuzzyFinder.binaryFindIndexByColor(sortedFuzzies, "pink");
        assertEquals(-1, index);
    }


}
