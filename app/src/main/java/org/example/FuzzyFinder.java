package org.example;

import java.util.ArrayList;

public class FuzzyFinder {


//Linear Search
//Go sequential through list until found or error
  public static int linearFindIndexByColor(ArrayList<Fuzzy> fuzzies, String color) {
    if (fuzzies == null || color == null) return -1;

    for (int i = 0; i < fuzzies.size(); i++) {
      Fuzzy f = fuzzies.get(i);
      if (f != null && color.equalsIgnoreCase(f.color)) {
        return i;
      }
    }
    return -1; // not found
  }


//Binary Search 
//Keep spliting list until found or error
  public static int binaryFindIndexByColor(ArrayList<Fuzzy> fuzzies, String color) {
    if (fuzzies == null || color == null || fuzzies.isEmpty()) return -1;

    int left = 0;
    int right = fuzzies.size() - 1;

    while (left <= right) {
      int mid = left + (right - left) / 2;
      Fuzzy midFuzzy = fuzzies.get(mid);
      int cmp = midFuzzy.color.compareToIgnoreCase(color);

      if (cmp == 0) return mid;
      if (cmp < 0) left = mid + 1;
      else right = mid - 1;
    }
    return -1; // not found
  }
}
