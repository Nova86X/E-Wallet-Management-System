package client;

import server.BankInterface;
import java.awt.Color;
import java.awt.Font;
import javax.swing.*;

import server.BankInterface;

import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener; 
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class Login extends JFrame implements ActionListener{ 
    JButton login, clear, SignUp; 
    JTextField accountNoText; 
    JPasswordField pinText;
    
    public Login(){
        setTitle("AUTOMATED TELLER MACHINE");
        setLayout(null);
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/logo.jpg")); 
        Image i2 = i1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT); 
        ImageIcon i3 = new ImageIcon(i2);
        
        JLabel label1 = new JLabel(i3);  
        add(label1);
        label1.setBounds(70,10,100,100); 
        
        JLabel heading = new JLabel("Welcome To ATM");  
        heading.setFont(new Font("Osward",Font.BOLD,38));
        heading.setBounds(200,40,400,40); 
        add(heading);
        
        JLabel cardno = new JLabel("Card No");  
        cardno.setFont(new Font("Osward",Font.BOLD,25));
        cardno.setBounds(70,150,100,20); 
        add(cardno);
        
        accountNoText = new JTextField(); 
        accountNoText.setBounds(200, 150, 300, 25); 
        accountNoText.setFont(new Font("Oswan",Font.PLAIN,14));
        add(accountNoText);
        
        JLabel pin = new JLabel("Pin");  
        pin.setFont(new Font("Osward",Font.BOLD,25));
        pin.setBounds(70,210,100,20); 
        add(pin); 
        
        pinText = new JPasswordField(); 
        pinText.setBounds(200, 210, 300, 25); 
        add(pinText); 
        
        login = new JButton("Login"); 
        login.setBounds(400, 250, 100, 25); 
        login.setBackground(Color.BLACK); 
        login.setForeground(Color.WHITE); 
        login.addActionListener(this); 
        login.setBorder(BorderFactory.createEmptyBorder()); 
        add(login); 
        
        clear = new JButton("Clear"); 
        clear.setBounds(200, 250, 100, 25); 
        clear.setBackground(Color.BLACK); 
        clear.setForeground(Color.WHITE);
        clear.addActionListener(this);
        clear.setBorder(BorderFactory.createEmptyBorder()); 
        add(clear);  
        
        SignUp = new JButton("Sign Up"); 
        SignUp.setBounds(200, 300, 300, 25); 
        SignUp.setBackground(Color.BLACK); 
        SignUp.setForeground(Color.WHITE);
        SignUp.addActionListener(this);
        SignUp.setBorder(BorderFactory.createEmptyBorder()); 
        add(SignUp);  
         
        getContentPane().setBackground(Color.WHITE);
        setSize(600,400); 
        setVisible(true);
        setLocation(350,200); 
    }
    
    public static void main(String[] args) {
        new Login();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == clear){
            accountNoText.setText(""); 
            pinText.setText("");
        } else if(e.getSource() == login) {
            String accountNumber = accountNoText.getText(); 
            String pinNumber = new String(pinText.getPassword()); 
            
            try {
                Registry registry = LocateRegistry.getRegistry("localhost", 1099);
                BankInterface bank = (BankInterface) registry.lookup("BankService");
                
                if (bank.validateLogin(accountNumber, pinNumber)) {
                    setVisible(false);
                    new Transactions(accountNumber);
                } else {
                    JOptionPane.showMessageDialog(null, "Incorrect card number or pin");
                }
            } catch(Exception ex){
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, ex.getMessage());
            } 
        } else if(e.getSource() == SignUp){
            setVisible(false); 
            new Signup();
        }
    }
}