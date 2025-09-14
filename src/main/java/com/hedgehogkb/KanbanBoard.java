package com.hedgehogkb;

import java.awt.Color;
import java.awt.Graphics;
import java.util.ArrayList;

public class KanbanBoard {
    public final int BUCKET_GAP = 10; //gap between buckets in pixels. Also the gap between the edge.

    private ArrayList<Bucket> buckets;

    public KanbanBoard() {
        this.buckets = new ArrayList<>();
    }

    public void addBucket(Bucket bucket) {
        buckets.add(bucket);
    }

    public void drawBuckets(Graphics g, int width, int height) {
        int bucketWidth = (width - (BUCKET_GAP * (buckets.size() + 1))) / buckets.size();
        for (int i = 0; i < buckets.size(); i++) {
            int startingX = BUCKET_GAP * (i + 1) +  (bucketWidth * i);
            
            g.setColor(Color.black);
            g.fillRect(startingX, 0, bucketWidth, height);
        }
    }
}
