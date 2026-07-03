package com.mycompany.proyectomusicareproductor.servicio;

import java.awt.Color;
import java.awt.Graphics;
import javax.swing.JPanel;
import javax.swing.Timer;

public class FondoAnimadoPanel extends JPanel {

    private int movimiento = 0;

    public FondoAnimadoPanel() {

        Timer timer = new Timer(40, e -> {
            movimiento += 2;

            if (movimiento > getWidth()) {
                movimiento = 0;
            }

            repaint();
        });

        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.setColor(Color.BLACK);
        g.fillRect(0, 0, getWidth(), getHeight());

        g.setColor(new Color(0, 153, 255, 90));
        g.fillOval(movimiento - 120, 80, 180, 180);

        g.setColor(new Color(0, 80, 180, 80));
        g.fillOval(getWidth() - movimiento, 260, 140, 140);

        g.setColor(new Color(0, 153, 255, 45));
        g.fillOval(movimiento / 2, 420, 220, 220);
    }
}