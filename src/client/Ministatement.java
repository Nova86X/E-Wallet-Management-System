package client;

import server.BankInterface;
import javax.swing.JFrame; 
import javax.swing.JLabel; 
import java.awt.Color; 
import javax.swing.JOptionPane;

import server.BankInterface;

import java.sql.ResultSet;
import java.time.LocalDateTime;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Vector;

public class Ministatement extends JFrame{
    String accountNumber; 
    
    public Ministatement(String accountNumber){
        this.accountNumber = accountNumber;  
        setTitle("Mini Statement"); 
        setLayout(null); 
         
         
        
        JLabel bank = new JLabel("E-Wallet Management System");
        bank.setBounds(140,20,150,20); 
        add(bank);
        
        
        
        JLabel card = new JLabel(); 
        card.setBounds(15,70,300,20);  
        add(card);  
        if (accountNumber != null && accountNumber.length() >= 12) {
            card.setText("Account Number : " + accountNumber.substring(0, 4) + "XXXXXXXX" + accountNumber.substring(12));
        } else if (accountNumber != null && accountNumber.length() > 4) {
            card.setText("Account Number : " + accountNumber.substring(0, 4) + "XXXXXXXX");
        } else {
            card.setText("Account Number : " + accountNumber);
        }
        
        
        JLabel mini = new JLabel(); 
        mini.setBounds(20,100,400,200);
        add(mini);
        
        JLabel balance = new JLabel(); 
        balance.setBounds(15,305,200,20); 
        add(balance); 
        
        
        try{
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);
            BankInterface comp = (BankInterface) registry.lookup("BankService");

            // Server မှ history များကို ရယူခြင်း
            Vector<String> transactions = comp.getMiniStatement(accountNumber);
            for(String trans : transactions){
                mini.setText(mini.getText() + "<html>" + trans + "<br><br><html>");
            }

            double bal = comp.getBalance(accountNumber);
            balance.setText("Your account balance is " + bal + "Rs/-");

        }catch(Exception e){
            JOptionPane.showMessageDialog(null, e.getMessage());
            e.printStackTrace();
        }
        
        setSize(400,400); 
        setLocation(20,20);  
        getContentPane().setBackground(Color.WHITE); 
        setVisible(true);         
    }
    
    public static void main(String[] args){
        new Ministatement("5046343254540921"); 
    }
}
