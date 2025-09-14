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
        for (int i = 0; i < bucketCount; i++) {
            board.addBucket(new Bucket());
        }

        KanbanDisplay display = new KanbanDisplay(board);
        display.setVisibility(true);
    }
}
