package com.hedgehogkb;


public class App 
{
    public static void main( String[] args )
    {
        //KanbanBoard kanbanBoard = new KanbanBoard();

        Bucket bucket = new Bucket();

        for (int i = 0; i < 20; i++) {

            int immediacy = (int) (Math.random() * 10);
            BoardItem item = new BoardItem("title-"+i, "text", immediacy);

            bucket.addItem(item);
        }

        //bucket.printItems();
        int bucketCount = 3;

        KanbanBoard board = new KanbanBoard();
        board.addBucket(bucket);
        for (int i = 0; i < bucketCount; i++) {
            Bucket curBucket = new Bucket();
            for (int v = 0; v < (int) (Math.random() * 20); v++) {
                curBucket.addItem(new BoardItem());
            }
            board.addBucket(curBucket);
        }

        KanbanDisplay display = new KanbanDisplay(board);
        display.setVisibility(true);
    }
}
