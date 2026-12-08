
package trafficlight;

import javax.swing.*;
import java.awt.*;

class Signal extends JPanel {

    int ticker = 0;   

    JLabel etiket = new JLabel("Red: 10 sn");

    Timer timer = new Timer(1000, e -> {
        ticker += 1;

        if (ticker >= 20) {     
            ticker = 0;
        }
        if (ticker < 10) {
            etiket.setText("Red: " + (10 - ticker) + " sn");
        } else if (ticker < 13) {
            etiket.setText("Yellow: " + (13 - ticker) + " sn");
        } else {
            etiket.setText("Green: " + (20 - ticker) + " sn");
        }

        repaint();               
    });

    Signal() {
        timer.start();           
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.setColor(Color.BLACK);
        g.fillRect(30, 30, 100, 250);

        if (ticker < 10) {
            
            g.setColor(Color.RED);
            g.fillOval(50, 40, 60, 60);
            g.setColor(Color.YELLOW.darker().darker());
            g.fillOval(50, 120, 60, 60);
            g.setColor(Color.GREEN.darker().darker());
            g.fillOval(50, 200, 60, 60);

        } else if (ticker < 13) {
            
            g.setColor(Color.RED.darker().darker());
            g.fillOval(50, 40, 60, 60);
            g.setColor(Color.YELLOW);
            g.fillOval(50, 120, 60, 60);
            g.setColor(Color.GREEN.darker().darker());
            g.fillOval(50, 200, 60, 60);

        } else {
           
            g.setColor(Color.RED.darker().darker());
            g.fillOval(50, 40, 60, 60);
            g.setColor(Color.YELLOW.darker().darker());
            g.fillOval(50, 120, 60, 60);
            g.setColor(Color.GREEN);
            g.fillOval(50, 200, 60, 60);
        }
    }
}

public class TrafficLight {

    public static void main(String[] args) {
        Signal signal = new Signal();
        JFrame f = new JFrame("Traffic Light Controller");
        JButton btn = new JButton("Restart");

        btn.addActionListener(e -> {
            signal.timer.restart();
            signal.ticker = 0;
            signal.etiket.setText("Red: 10 sn");
            signal.repaint();
        });

        JPanel panel = new JPanel();
        panel.add(btn);
        panel.add(signal.etiket);

        f.add(signal, BorderLayout.CENTER);
        f.add(panel, BorderLayout.SOUTH);

        f.setSize(200, 380);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}
