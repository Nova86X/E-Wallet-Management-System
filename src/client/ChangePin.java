package client;

import javax.swing.*;

import server.BankInterface;

import java.awt.*;
import java.awt.event.*;
import java.rmi.registry.*;

public class ChangePin extends JFrame implements ActionListener {
    JPasswordField tfNewPin, tfRePin;
    JButton change, back;
    String accountNumber;
    boolean isFirstLogin;

    public ChangePin(String accountNumber, boolean isFirstLogin) {
        this.accountNumber = accountNumber;
        this.isFirstLogin = isFirstLogin;
        setLayout(null);

        if (isFirstLogin) {
            getContentPane().setBackground(Color.WHITE);

            JLabel text = new JLabel("CHANGE YOUR PIN");
            text.setFont(new Font("Raleway", Font.BOLD, 22));
            text.setBounds(150, 30, 300, 30);
            add(text);

            JLabel lblNewPin = new JLabel("New PIN:");
            lblNewPin.setBounds(100, 100, 100, 30);
            add(lblNewPin);

            tfNewPin = new JPasswordField();
            tfNewPin.setBounds(200, 100, 200, 30);
            add(tfNewPin);

            JLabel lblRePin = new JLabel("Confirm PIN:");
            lblRePin.setBounds(100, 150, 100, 30);
            add(lblRePin);

            tfRePin = new JPasswordField();
            tfRePin.setBounds(200, 150, 200, 30);
            add(tfRePin);

            change = new JButton("CHANGE");
            change.setBounds(150, 220, 120, 30);
            add(change);

            back = new JButton("EXIT");
            back.setBounds(300, 220, 120, 30);
            add(back);

            setSize(500, 350);
            setLocation(400, 200);
            setUndecorated(false);

        } else {
            ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
            Image i2 = i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
            ImageIcon i3 = new ImageIcon(i2);
            JLabel image = new JLabel(i3);
            image.setBounds(0, 0, 900, 900);
            add(image);

            JLabel text = new JLabel("CHANGE YOUR PIN");
            text.setForeground(Color.WHITE);
            text.setFont(new Font("System", Font.BOLD, 16));
            text.setBounds(170, 300, 400, 35);
            image.add(text);

            JLabel lblNewPin = new JLabel("New PIN:");
            lblNewPin.setForeground(Color.WHITE);
            lblNewPin.setFont(new Font("System", Font.BOLD, 14));
            lblNewPin.setBounds(160, 350, 150, 25);
            image.add(lblNewPin);

            tfNewPin = new JPasswordField();
            tfNewPin.setFont(new Font("Raleway", Font.BOLD, 14));
            tfNewPin.setBounds(310, 350, 150, 25);
            image.add(tfNewPin);

            JLabel lblRePin = new JLabel("Re-Enter PIN:");
            lblRePin.setForeground(Color.WHITE);
            lblRePin.setFont(new Font("System", Font.BOLD, 14));
            lblRePin.setBounds(160, 390, 150, 25);
            image.add(lblRePin);

            tfRePin = new JPasswordField();
            tfRePin.setFont(new Font("Raleway", Font.BOLD, 14));
            tfRePin.setBounds(310, 390, 150, 25);
            image.add(tfRePin);

            change = new JButton("CHANGE");
            change.setBounds(355, 485, 150, 30);
            image.add(change);

            back = new JButton("BACK");
            back.setBounds(355, 520, 150, 30);
            image.add(back);

            setSize(900, 900);
            setLocation(300, 0);
            setUndecorated(true);
        }

        change.addActionListener(this);
        back.addActionListener(this);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == change) {
            String npin = new String(tfNewPin.getPassword());
            String rpin = new String(tfRePin.getPassword());

            if (npin.equals("") || rpin.equals("")) {
                JOptionPane.showMessageDialog(null, "Please enter PIN");
                return;
            }
            if (!npin.equals(rpin)) {
                JOptionPane.showMessageDialog(null, "PIN does not match");
                return;
            }

            try {
                Registry registry = LocateRegistry.getRegistry("localhost", 1099);
                BankInterface bank = (BankInterface) registry.lookup("BankService");
                
                boolean success = bank.changePin(accountNumber, npin);
                if (success) {
                    JOptionPane.showMessageDialog(null, "PIN Changed Successfully!");
                    setVisible(false);
                    
                    if (isFirstLogin) {
                        new Login();
                    } else {
                        new Transactions(accountNumber).setVisible(true);
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "Failed to change PIN");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (ae.getSource() == back) {
            setVisible(false);
            if (isFirstLogin) {
                System.exit(0);
            } else {
                new Transactions(accountNumber).setVisible(true);
            }
        }
    }
}