package com.hedgehogkb;

/**
 * Hello world!
 *
 */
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

        bucket.printItems();
    }
}
