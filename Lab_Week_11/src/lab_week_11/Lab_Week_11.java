package lab_week_11;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Lab_Week_11 {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Traffic Light Controller");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        TrafficLight panel = new TrafficLight();
        frame.add(panel, BorderLayout.CENTER);

        JButton restartButton = new JButton("Restart");
        restartButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                panel.restart();
            }
        });
        frame.add(restartButton, BorderLayout.SOUTH);

        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}

class TrafficLight extends JPanel {
    private int activeLight = 0;
    private int seconds = 0;
    private Timer timer;
    private JLabel statusLabel;

    public TrafficLight() {
        setPreferredSize(new Dimension(220, 460));
        setBackground(Color.WHITE);
        setLayout(new BorderLayout());

        statusLabel = new JLabel("Red - 10s", SwingConstants.CENTER);
        statusLabel.setFont(new Font("Arial", Font.BOLD, 16));
        statusLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));
        add(statusLabel, BorderLayout.SOUTH);

        timer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                seconds++;

                if (activeLight == 0 && seconds >= 10) {
                    activeLight = 1;
                    seconds = 0;
                    repaint();
                } else if (activeLight == 1 && seconds >= 3) {
                    activeLight = 2;
                    seconds = 0;
                    repaint();
                } else if (activeLight == 2 && seconds >= 7) {
                    activeLight = 0;
                    seconds = 0;
                    repaint();
                }

                updateLabel();
            }
        });
        timer.start();
    }

    private void updateLabel() {
        if (activeLight == 0) {
            statusLabel.setText("Red - " + (10 - seconds) + "s");
        } else if (activeLight == 1) {
            statusLabel.setText("Yellow - " + (3 - seconds) + "s");
        } else {
            statusLabel.setText("Green - " + (7 - seconds) + "s");
        }
    }

    public void restart() {
        activeLight = 0;
        seconds = 0;
        updateLabel();
        timer.restart();
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int housingWidth = 120;
        int housingHeight = 340;
        int housingX = (getWidth() - housingWidth) / 2;
        int housingY = 25;

        g2d.setColor(Color.DARK_GRAY);
        g2d.fillRoundRect(housingX, housingY, housingWidth, housingHeight, 25, 25);

        int diameter = 80;
        int lampX = housingX + (housingWidth - diameter) / 2;
        int gap = 25;

        int redY = housingY + gap;
        int yellowY = redY + diameter + gap;
        int greenY = yellowY + diameter + gap;

        g2d.setColor(activeLight == 0 ? Color.RED : new Color(90, 20, 20));
        g2d.fillOval(lampX, redY, diameter, diameter);

        g2d.setColor(activeLight == 1 ? Color.YELLOW : new Color(90, 90, 20));
        g2d.fillOval(lampX, yellowY, diameter, diameter);

        g2d.setColor(activeLight == 2 ? Color.GREEN : new Color(20, 70, 20));
        g2d.fillOval(lampX, greenY, diameter, diameter);
    }
}