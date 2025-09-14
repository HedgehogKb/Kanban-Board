package com.hedgehogkb;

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
            
            buckets.get(i).drawBucket(g, startingX, 0, bucketWidth, height);
        }
    }

    public Bucket checkCollision(int mouseX, int mouseY, int width, int height) {
        int bucketWidth = (width - (BUCKET_GAP * (buckets.size() + 1))) / buckets.size();
        for (int i = 0; i < buckets.size(); i++) {
            int startingX = BUCKET_GAP * (i + 1) +  (bucketWidth * i);
            int endingX = startingX + bucketWidth;

            int startingY = 0;
            int endingY = height;
            
            if (mouseX >= startingX && mouseX <= endingX &&
                mouseY >= startingY && mouseY <= endingY) {
                return (buckets.get(i));
            }
        }
        return null;
    }
}
