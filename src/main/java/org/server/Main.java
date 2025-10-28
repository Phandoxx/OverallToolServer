package org.server;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;

public class Main {
    public static void main(String[] args) throws Exception {
        MainFrame MainFrame = new MainFrame();
        MainFrame.setLayout(new BorderLayout());

        JPanel controlPanel = new JPanel();  // independent panel
        controlPanel.setBackground(new Color(51, 51, 51));

        JButton stopButton = new JButton();
        stopButton.setText("Close/Stop");
        stopButton.setFont(new Font("Times New Roman", Font.BOLD, 16));
        stopButton.setForeground(Color.WHITE);
        stopButton.setBackground(Color.DARK_GRAY);
        stopButton.setBounds(500, 100, 100, 30);
        controlPanel.add(stopButton);

        JButton startButton = new JButton();
        startButton.setText("Start");
        startButton.setFont(new Font("Times New Roman", Font.BOLD, 16));
        startButton.setForeground(Color.WHITE);
        startButton.setBackground(Color.DARK_GRAY);
        startButton.setBounds(550, 100, 200, 30);
        controlPanel.add(startButton);

        MainFrame.add(controlPanel, BorderLayout.SOUTH);  // always visible at bottom


        JTabbedPane tabbedPane = new JTabbedPane();
        JPanel settingsPanel = new JPanel();
        JPanel secondPanel = new JPanel();

        settingsPanel.setBackground(new Color(31, 31, 31));
        settingsPanel.setLayout(new BoxLayout(settingsPanel, BoxLayout.Y_AXIS));

        secondPanel.setBackground(new Color(31, 31, 31));
        secondPanel.setLayout(new BoxLayout(secondPanel, BoxLayout.Y_AXIS));

        tabbedPane.addTab("second", secondPanel);
        tabbedPane.addTab("Settings", settingsPanel);
        MainFrame.add(tabbedPane, BorderLayout.CENTER);

        MainFrame.setVisible(true);

        startButton.addActionListener(e -> {
            Thread socketThread = new Thread(() -> {
                try {
                    SocketServer server = new SocketServer();
                    server.startServer();
                } catch (Exception ex) {
                    // Handle or log exceptions properly
                    ex.printStackTrace();
                }
            });

            socketThread.setName("SocketServer-Thread"); // optional, for clarity
            socketThread.start(); // start the thread
        });


        stopButton.addActionListener(e -> {
            System.out.println("Close/Stop button clicked!");
            System.exit(0);
        });

    }
}
