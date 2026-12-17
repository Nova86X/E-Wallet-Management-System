package client;

import server.BankInterface;
import java.awt.Color;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;  
import java.sql.ResultSet;
import javax.swing.JOptionPane;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class BalanceEnquiry extends JFrame implements ActionListener{ 
    String accountNumber; 
    JButton backButton; 
    
    public BalanceEnquiry(String accountNumber){
        this.accountNumber = accountNumber; 
         
        setLayout(null); 
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg")); 
        Image i2 = i1.getImage().getScaledInstance(700, 750, Image.SCALE_DEFAULT); 
        ImageIcon i3 = new ImageIcon(i2); 
        
        JLabel l1 = new JLabel(i3); 
        l1.setBounds(0, 0, 700, 750);
        l1.setLayout(null); 
        add(l1); 
        
       
        try{ 
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);
            BankInterface comp = (BankInterface) registry.lookup("BankService");
            
            double currentBalance = comp.getBalance(accountNumber);
            
    
            JLabel lAfter = new JLabel("Current Balance: " + currentBalance + " Rs/-");  
            lAfter.setBounds(130, 250, 300, 20);  
            lAfter.setForeground(Color.WHITE);
            l1.add(lAfter); 
            
        }catch(Exception ex){
            JLabel errorLabel = new JLabel("Error connecting to server.");
            errorLabel.setBounds(130, 250, 250, 20);
            errorLabel.setForeground(Color.RED);
            l1.add(errorLabel);
            ex.printStackTrace();
        }
        
        backButton = new JButton("Back"); 
        backButton.setBounds(260, 435, 140, 25); 
        backButton.addActionListener(this);
        l1.add(backButton);
        
        setSize(700, 750);     
        setLocation(300, 0);  
        setUndecorated(true);
        setVisible(true); 
    }
    
    public static void main(String[] args){
        new BalanceEnquiry(""); 
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == backButton){
            setVisible(false); 
            new Transactions(accountNumber);
        }
    }
}