package client;

import server.BankInterface;
import java.awt.Color;
import java.awt.Image;
import java.awt.event.ActionEvent;
import javax.swing.JFrame; 
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.time.LocalDateTime;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

import server.BankInterface;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;


public class WithDrawal extends JFrame implements ActionListener{ 
    JTextField cashWithDrawalAmountTextField;
    JButton withDrawButton,backButton;
    String accountNumber;
    public WithDrawal(String accountNumber){
        this.accountNumber = accountNumber; 
        
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg")); 
        Image i2 = i1.getImage().getScaledInstance(700, 750, Image.SCALE_DEFAULT); 
        ImageIcon i3 = new ImageIcon(i2); 
        
        JLabel l1 = new JLabel(i3); 
        l1.setBounds(0,0,700,750);
        add(l1); 
        
        JLabel depositLabel = new JLabel("Enter the withdrawal amount"); 
        depositLabel.setBounds(180,240,200,10);  
        depositLabel.setForeground(Color.WHITE); 
        l1.add(depositLabel); 
        
        cashWithDrawalAmountTextField = new JTextField();  
        cashWithDrawalAmountTextField.setBounds(180,270,200,25); 
        cashWithDrawalAmountTextField.setBorder(BorderFactory.createEmptyBorder());
        l1.add(cashWithDrawalAmountTextField);
        
        withDrawButton = new JButton("Withdraw"); 
        withDrawButton.setBounds(300,390,100,30);  
        withDrawButton.addActionListener(this);
        l1.add(withDrawButton); 
        
        backButton = new JButton("Back"); 
        backButton.setBounds(300,425,100,30);  
        backButton.addActionListener(this);
        l1.add(backButton); 
        
        setSize(700,750);     
        setLocation(300,0);  
        setUndecorated(true);
        setVisible(true); 
    }
    public static void main(String[] args){
        new WithDrawal("");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==withDrawButton){
            String withdrawalAmount = cashWithDrawalAmountTextField.getText();  
            
            try{ 
                if(withdrawalAmount.equals("")){
                    JOptionPane.showMessageDialog(null, "Please enter withdrawal amount...");
                    return;
                }
                
                Registry registry = LocateRegistry.getRegistry("localhost", 1099);
                BankInterface comp = (BankInterface) registry.lookup("BankService");
                
                boolean success = comp.withdrawMoney(accountNumber, Double.parseDouble(withdrawalAmount));
                
                if (success) {
                    JOptionPane.showMessageDialog(null, withdrawalAmount + " Rs/- withdrawn successfully from your account");
                    System.out.println("amount withdrawn successfully");
                    setVisible(false); 
                    new Transactions(accountNumber).setVisible(true);
                } else {
                    JOptionPane.showMessageDialog(null, "Withdrawal Failed! (Insufficient funds or minimum balance error)");
                }
                
            }catch(Exception ex){
                JOptionPane.showMessageDialog(null, ex.getMessage()); 
                ex.printStackTrace();
            }
            
        }else if(e.getSource()==backButton){
            setVisible(false); 
            new Transactions(accountNumber);
        }
    }
}