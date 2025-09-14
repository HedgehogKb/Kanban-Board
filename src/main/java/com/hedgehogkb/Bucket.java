package com.hedgehogkb;

import java.awt.Color;
import java.awt.Graphics;
import java.util.ArrayList;

public class Bucket {
    private final int ITEM_GAP = 10;
    private final int SCROLL_AMOUNT = 17;

    private ArrayList<BoardItem> items;
    private int scrollOffset;
    private int itemHeight;

    private String name;

    public Bucket() {
        this.items = new ArrayList<>();
        this.scrollOffset = 0;
        this.itemHeight = 20;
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

    public void drawBucket(Graphics g, int startingX, int startingY, int bucketWidth, int bucketHeight) {
        g.setColor(Color.black);
        g.fillRect(startingX, startingY, bucketWidth, bucketHeight);

        for (int i = 0; i < items.size(); i++) {
            int startingItemY = (ITEM_GAP * (i+1)) + (itemHeight * i) - scrollOffset;
            
            g.setColor(Color.gray);

            if (i == 0 ) {
                g.setColor(Color.red);
            } else if (i == items.size() -1) {
                g.setColor(Color.green);
            }

            g.fillRect(startingX, startingItemY, bucketWidth, itemHeight);
        }
    }
   
    public void printItems() {
        for (int i = 0; i < items.size(); i++) {
            BoardItem curItem = items.get(i);
            System.out.println(i + ": " + curItem.getTitle() + " - " + curItem.getImmediacyValue());
        }
    }

    public boolean scrollBucket(double scrollDirection, int height) {
        //scrollDirectoin being 1 means rotating downward
        if (!ableToScroll(scrollDirection, height)) {
            return false;
        }

        scrollOffset += (int) scrollDirection*SCROLL_AMOUNT;
        //System.out.println(scrollOffset);
        return true;
    }

    private boolean ableToScroll(double scrollDirection, int height) {
        System.out.println(scrollOffset);
        if (scrollOffset + (scrollDirection*SCROLL_AMOUNT) < 0) {
            return false;
        } 

        int maxscrollOffset = (ITEM_GAP * (items.size()+1)) + (itemHeight * items.size()) - height + itemHeight;
        if ((scrollOffset + (scrollDirection*SCROLL_AMOUNT) > maxscrollOffset) && !(scrollOffset > maxscrollOffset && scrollDirection < 0)) {
            return false;
        }

        return true;
    }

    private int getscrollOffset() {
        return this.scrollOffset;
    }
}
