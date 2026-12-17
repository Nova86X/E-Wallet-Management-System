package client;

import javax.swing.*;
import server.BankInterface;
import java.awt.*;
import java.awt.event.*;
import java.rmi.registry.*;

public class Transfer extends JFrame implements ActionListener {
    JTextField tfReceiver, tfName, tfAmount;
    JButton transfer, back;
    String accountNumber;

    public Transfer(String accountNumber) {
        this.accountNumber = accountNumber;
        setLayout(null);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0, 0, 900, 900);
        add(image);

        JLabel text = new JLabel("ENTER TRANSFER DETAILS");
        text.setForeground(Color.WHITE);
        text.setFont(new Font("System", Font.BOLD, 16));
        text.setBounds(170, 260, 400, 35);
        image.add(text);

        JLabel label1 = new JLabel("Receiver Acc No:");
        label1.setForeground(Color.WHITE);
        label1.setFont(new Font("System", Font.BOLD, 14));
        label1.setBounds(160, 310, 150, 25);
        image.add(label1);

        tfReceiver = new JTextField();
        tfReceiver.setFont(new Font("Raleway", Font.BOLD, 14));
        tfReceiver.setBounds(310, 310, 150, 25);
        image.add(tfReceiver);

        JLabel labelName = new JLabel("Receiver Name:");
        labelName.setForeground(Color.WHITE);
        labelName.setFont(new Font("System", Font.BOLD, 14));
        labelName.setBounds(160, 350, 150, 25);
        image.add(labelName);

        tfName = new JTextField();
        tfName.setFont(new Font("Raleway", Font.BOLD, 14));
        tfName.setBounds(310, 350, 150, 25);
        tfName.setEditable(false); 
        tfName.setBackground(Color.LIGHT_GRAY);
        image.add(tfName);

        tfReceiver.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                fetchReceiverName();
            }
        });

        
        JLabel label2 = new JLabel("Transfer Amount:");
        label2.setForeground(Color.WHITE);
        label2.setFont(new Font("System", Font.BOLD, 14));
        label2.setBounds(160, 390, 150, 25);
        image.add(label2);

        tfAmount = new JTextField();
        tfAmount.setFont(new Font("Raleway", Font.BOLD, 14));
        tfAmount.setBounds(310, 390, 150, 25);
        image.add(tfAmount);

        transfer = new JButton("Transfer");
        transfer.setBounds(355, 485, 150, 30);
        transfer.addActionListener(this);
        image.add(transfer);

        back = new JButton("Back");
        back.setBounds(355, 520, 150, 30);
        back.addActionListener(this);
        image.add(back);

        setSize(900, 900);
        setLocation(300, 0);
        setUndecorated(true);
        setVisible(true);
    }

    private void fetchReceiverName() {
        String receiverAcc = tfReceiver.getText().trim();
        if (!receiverAcc.isEmpty()) {
            try {
                Registry registry = LocateRegistry.getRegistry("localhost", 1099);
                BankInterface bank = (BankInterface) registry.lookup("BankService");
                
                String name = bank.getAccountHolderName(receiverAcc);
                if (name != null && !name.trim().isEmpty()) {
                    tfName.setText(name);
                } else {
                    tfName.setText("");
                    JOptionPane.showMessageDialog(null, "Account Number not found!");
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == transfer) {
            try {
                String receiverAcc = tfReceiver.getText().trim();
                String amountStr = tfAmount.getText().trim();
                
                if (receiverAcc.equals("") || amountStr.equals("")) {
                    JOptionPane.showMessageDialog(null, "Please fill all fields");
                    return;
                }
                
                if (tfName.getText().trim().equals("")) {
                    Registry registry = LocateRegistry.getRegistry("localhost", 1099);
                    BankInterface bank = (BankInterface) registry.lookup("BankService");
                    String name = bank.getAccountHolderName(receiverAcc);
                    if (name != null && !name.trim().isEmpty()) {
                        tfName.setText(name);
                    } else {
                        JOptionPane.showMessageDialog(null, "Account Number not found!");
                        return;
                    }
                }
                
                double amount = Double.parseDouble(amountStr);
                
                Registry registry = LocateRegistry.getRegistry("localhost", 1099);
                BankInterface bank = (BankInterface) registry.lookup("BankService");
                
                boolean success = bank.transferMoney(accountNumber, receiverAcc, amount);
                
                if (success) {
                    JOptionPane.showMessageDialog(null, "Rs " + amount + " Transferred Successfully!");
                    setVisible(false);
                    new Transactions(accountNumber).setVisible(true);
                } else {
                    JOptionPane.showMessageDialog(null, "Transfer Failed!");
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
                e.printStackTrace();
            }
        } else if (ae.getSource() == back) {
            setVisible(false);
            new Transactions(accountNumber).setVisible(true);
        }
    }
}