package com.project;

import javax.swing.*;
import java.awt.event.*;

public class LoginPage{
    public static void main(String[] args) {

        // Create the frame
        JFrame frame = new JFrame("Login Page");

        // Create labels
        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(20, 20, 80, 30);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(20, 60, 80, 30);

        // Create text fields
        JTextField userField = new JTextField();
        userField.setBounds(100, 20, 150, 30);

        JPasswordField passField = new JPasswordField();
        passField.setBounds(100, 60, 150, 30);

        // Create login button
        JButton loginButton = new JButton("Login");
        loginButton.setBounds(100, 100, 80, 30);

        // Add ActionListener for Login button
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String username = userField.getText();
                String password = new String(passField.getPassword());

                if (username.equals("Aamir khan") && password.equals("Aamirkhan04")) {
                    JOptionPane.showMessageDialog(frame, "Login Successful!");
                } else {
                    JOptionPane.showMessageDialog(frame, "Invalid Username or Password");
                }
            }
        });

        // Add components to frame
        frame.add(userLabel);
        frame.add(userField);
        frame.add(passLabel);
        frame.add(passField);
        frame.add(loginButton);

        // Frame settings
        frame.setSize(300, 200);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null); // Center window
        frame.setVisible(true);
    }
}
