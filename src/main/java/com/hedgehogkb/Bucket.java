package com.hedgehogkb;

import java.util.ArrayList;

public class Bucket {
    private ArrayList<BoardItem> items;

    private String name;

    public Bucket() {
        this.items = new ArrayList<>();
    }

    public void addItem(BoardItem item) {
        int index = findItemIndex(item, 0, items.size());
        items.add(index, item);
    }
    
    private int findItemIndex(BoardItem item, int startIndex, int endIndex) {
        if (items.isEmpty()) {
            return 0;
        }

        double immediacy = item.getImmediacyValue();
        int midPoint = (startIndex + endIndex) / 2;

        if (startIndex >= endIndex) {
            return midPoint;
        }

        BoardItem comparisonItem = items.get(midPoint);
        double comparisonImmediacy = comparisonItem.getImmediacyValue();

        if (immediacy < comparisonImmediacy) {
            return findItemIndex(item, midPoint+1, endIndex);
        } else if (immediacy > comparisonImmediacy) {
            return findItemIndex(item, startIndex, midPoint);
        } else {
            while (comparisonImmediacy == immediacy && midPoint < items.size() - 1) {
                midPoint++;
                comparisonItem = items.get(midPoint);
                comparisonImmediacy = comparisonItem.getImmediacyValue();
            }
            return midPoint;
        }
    }

    public void printItems() {
        for (int i = 0; i < items.size(); i++) {
            BoardItem curItem = items.get(i);
            System.out.println(i + ": " + curItem.getTitle() + " - " + curItem.getImmediacyValue());
        }
    }

}
