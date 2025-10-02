package com.practice;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import com.practice.CandyStick.Color;
import com.practice.exception.EmptyBagException;
import com.practice.exception.InvalidCandyException;

public class CandyMan {
    List<CandyStick> bag = new ArrayList<>();
    int sumSizes = 0;
    int redCandies = 0;
    int greenCandies = 0;

    void addRandomCandies() {
        Random rand = new Random();
        int total = rand.nextInt(100);
        for (int i = 1; i <= total; i++) {
            Color[] colors = Color.values();
            Random randomColorPicker = new Random();
            Color color = colors[randomColorPicker.nextInt(colors.length)];
            CandyStick candy = new CandyStick(new Random().nextInt(1, 50), color);
            addCandy(candy);
        }
    }

    void addCandy(CandyStick candy) {
      bag.add(candy);
      sumSizes = sumSizes + candy.getSize();
      if (candy.getColor() == Color.RED) {
        redCandies = redCandies + 1;
      } else if (candy.getColor() == Color.GREEN) {
        greenCandies = greenCandies + 1;
      } else {
        throw new InvalidCandyException();
      }
    }

    void checkIfEmpty() {
      if (bag.isEmpty()) {
        throw new EmptyBagException();
      }
    }

    CandyStick getARandomCandy() {
      checkIfEmpty();
      Random rand = new Random();
      int randNum = rand.nextInt(bag.size());
      CandyStick candy = bag.get(randNum);
      bag.remove(candy);
      sumSizes = sumSizes - candy.getSize();
      if (candy.getColor() == Color.RED) {
        redCandies = redCandies - 1;
      } else if (candy.getColor() == Color.GREEN) {
        greenCandies = greenCandies - 1;
      } else {
        throw new IllegalArgumentException("Candy must be red or green.");
      }
      return candy;
    }

    int getTotalAmount() {
        return greenCandies + redCandies;
    }

    int getAverageSize() {
      checkIfEmpty();
      int totalCandies = getTotalAmount();
      return sumSizes / totalCandies;
    }

    double getGreenCandyChance() {
      checkIfEmpty();
      int totalCandies = getTotalAmount();
      double decimal = (double) greenCandies / totalCandies;
      return Math.round(decimal * 100.0) / 100.0;
    }

    double getRedCandyChance() {
      checkIfEmpty();
      int totalCandies = getTotalAmount();
      double decimal = (double) redCandies / totalCandies;
      return Math.round(decimal * 100.0) / 100.0;
    }

    void emptyCandyBag() {
        bag.clear();
        sumSizes = 0;
        redCandies = 0;
        greenCandies = 0;
    }
}
