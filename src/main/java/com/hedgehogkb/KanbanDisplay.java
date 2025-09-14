package com.hedgehogkb;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.ComponentEvent;
import java.awt.event.ComponentListener;

import javax.swing.JFrame;
import javax.swing.JPanel;

public class KanbanDisplay {
    private JFrame frame;
    private JPanel panel;

    private int width;
    private int height;
    private KanbanBoard board;

    public KanbanDisplay() {
        this.width = 800;
        this.height = 600;

        frame = new JFrame("Kanban Board");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //TODO: Will need to do nothing on close in order to allow for saving, or just autosave.
        frame.setSize(width, height);

        panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                g.setColor(Color.blue);
                g.fillRect(0, 0, width, height);
                board.drawBuckets(g, width, height);
            }
        };
        frame.add(panel);

        addComponentListeners();
    }

    public KanbanDisplay(KanbanBoard board) {
        this();
        this.board = board;
    }

    public void setVisibility(boolean visible) {
        frame.setVisible(visible);
        panel.repaint();
    }

    public final void addComponentListeners() {
        panel.addComponentListener(new ComponentListener() {
            @Override
            public void componentResized(ComponentEvent e) {
                System.out.println("resized");
                width = panel.getWidth();
                height = panel.getHeight();
                panel.repaint();
            }

            @Override
            public void componentMoved(ComponentEvent e) {
            }

            @Override
            public void componentShown(ComponentEvent e) {
            }

            @Override
            public void componentHidden(ComponentEvent e) {
            }
            
        });
    }
}
