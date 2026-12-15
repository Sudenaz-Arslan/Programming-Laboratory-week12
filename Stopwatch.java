package lab2;
import javax.swing.*;
import java.awt.*;

public class Stopwatch {
    static int seconds = 0;
    static int count = 0;

    public static void main(String[] args) {
        JFrame frame = new JFrame("Stopwatch");
        frame.setSize(450, 350);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());
        
        JLabel timeLabel = new JLabel("00:00", SwingConstants.CENTER);
        timeLabel.setFont(new Font("Arial", Font.BOLD, 40));
        
        JTextArea recordArea = new JTextArea();
        recordArea.setEditable(false);
        
        Timer timer = new Timer(1000, e -> {
            seconds++;
            timeLabel.setText(String.format("%02d:%02d", seconds / 60, seconds % 60));
        });
        
        JButton startButton = new JButton("Start");
        startButton.addActionListener(e -> {
            if (!timer.isRunning()) {
                timer.start();
            }
        });
        
        JButton stopButton = new JButton("Stop");
        stopButton.addActionListener(e -> timer.stop());
        
        JButton recordButton = new JButton("Record");
        recordButton.addActionListener(e -> {
            count++;
            recordArea.append(count + "  " + timeLabel.getText() + "\n");
        });
        
        JButton restartButton = new JButton("Restart");
        restartButton.addActionListener(e -> {
            seconds = 0;
            count = 0;
            timeLabel.setText("00:00");
            recordArea.setText("");
            timer.restart();
        });
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(startButton);
        buttonPanel.add(stopButton);
        buttonPanel.add(recordButton);
        buttonPanel.add(restartButton);
        
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(timeLabel, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        frame.add(topPanel, BorderLayout.NORTH);
        frame.add(new JScrollPane(recordArea), BorderLayout.CENTER);
        frame.setVisible(true);
    }
}