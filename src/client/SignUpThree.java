package client;

import server.BankInterface;
import server.Conn;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;
import javax.swing.*; 

public class SignUpThree extends JFrame implements ActionListener{
    
    JRadioButton r1, r2;
    JCheckBox c1, c2, c3, c4, c5, c6, c7;
    JButton next, cancel, back; 
    String formNo;
     
    
    public SignUpThree(String formNo){   
        this.formNo = formNo; 
        setLayout(null);
        
        JLabel l1 = new JLabel("Account Details"); 
        l1.setFont(new Font("Raleway",Font.ITALIC,22)); 
        l1.setForeground(Color.BLACK);
        l1.setBounds(300,40,400,50);  
        add(l1);  
        
        JLabel type = new JLabel("Account Type"); 
        type.setFont(new Font("Raleway",Font.BOLD,18)); 
        type.setForeground(Color.BLACK);
        type.setBounds(100,100,200,20); 
        add(type);    
        
        r1 = new JRadioButton("Saving Account"); 
        r1.setBounds(100, 130, 200, 20); 
        r1.setFont(new Font("Raleway",Font.BOLD,16));
        r1.setForeground(Color.BLACK);
        r1.setBackground(Color.GRAY);
        add(r1); 
        
        r2 = new JRadioButton("Current Account"); 
        r2.setBounds(100,160,200,20); 
        r2.setFont(new Font("Raleway",Font.BOLD,16));
        r2.setForeground(Color.BLACK);
        r2.setBackground(Color.GRAY);
        add(r2); 
        
        ButtonGroup groupButton1 = new ButtonGroup(); 
        groupButton1.add(r1);
        groupButton1.add(r2);
        
        JLabel cardNumberLabel = new JLabel("Card Number"); 
        cardNumberLabel.setFont(new Font("Raleway",Font.BOLD,18)); 
        cardNumberLabel.setBounds(100,225,200,20); 
        cardNumberLabel.setBackground(Color.GRAY);
        cardNumberLabel.setForeground(Color.BLACK);
        add(cardNumberLabel);  
        
        JLabel dummyCardNumber = new JLabel("XXXX-XXXX-XXXX-5662"); 
        dummyCardNumber.setFont(new Font("Raleway",Font.BOLD,18));  
        dummyCardNumber.setBounds(290,225,400,20); 
        dummyCardNumber.setBackground(Color.GRAY);
        dummyCardNumber.setForeground(Color.BLACK);
        add(dummyCardNumber);
        
        JLabel cardDetail = new JLabel("Your 16-Digit Card Number"); 
        cardDetail.setFont(new Font("Raleway",Font.BOLD,12));  
        cardDetail.setBounds(100,250,400,15); 
        cardDetail.setBackground(Color.GRAY); 
        cardDetail.setForeground(Color.BLACK);
        add(cardDetail); 
        
        JLabel pinLabel = new JLabel("PIN"); 
        pinLabel.setFont(new Font("Raleway",Font.BOLD,18)); 
        pinLabel.setBounds(100,280,100,20); 
        pinLabel.setBackground(Color.GRAY);
        pinLabel.setForeground(Color.BLACK);
        add(pinLabel);  
        
        JLabel dummyPin = new JLabel("XXXXXX"); 
        dummyPin.setFont(new Font("Raleway",Font.BOLD,18));  
        dummyPin.setBounds(290,280,100,20); 
        dummyPin.setBackground(Color.GRAY);
        dummyPin.setForeground(Color.BLACK);
        add(dummyPin); 
        
        JLabel pinDetail = new JLabel("Your 6-digit PIN Number"); 
        pinDetail.setFont(new Font("Raleway",Font.BOLD,12));  
        pinDetail.setBounds(100,305,300,15); 
        pinDetail.setBackground(Color.GRAY); 
        pinDetail.setForeground(Color.BLACK);
        add(pinDetail);
        
        JLabel serviceLabel = new JLabel("Services Required:"); 
        serviceLabel.setFont(new Font("Raleway",Font.BOLD,18));  
        serviceLabel.setBounds(100,350,300,15); 
        serviceLabel.setBackground(Color.GRAY); 
        serviceLabel.setForeground(Color.BLACK);
        add(serviceLabel); 
        
        c1 = new JCheckBox("ATM Card") ;
        c1.setFont(new Font("Raleway",Font.BOLD,16));
        c1.setBounds(100,375,150,20);  
        c1.setBackground(Color.GRAY);
        c1.setForeground(Color.BLACK);
        add(c1); 
        
        c2 = new JCheckBox("Internet Banking");
        c2.setFont(new Font("Raleway",Font.BOLD,16));
        c2.setBounds(260,375,200,20); 
        c2.setBackground(Color.GRAY);
        c2.setForeground(Color.BLACK);
        add(c2); 
        
        c3 = new JCheckBox("Mobile Banking") ;
        c3.setFont(new Font("Raleway",Font.BOLD,16));
        c3.setBounds(100,400,150,20); 
        c3.setBackground(Color.GRAY);
        c3.setForeground(Color.BLACK);
        add(c3); 
        
        c4 = new JCheckBox("Email & SMS Alerts");
        c4.setFont(new Font("Raleway",Font.BOLD,16));
        c4.setBounds(260,400,200,20); 
        c4.setBackground(Color.GRAY);
        c4.setForeground(Color.BLACK);
        add(c4); 
        
        c5 = new JCheckBox("Cheque Book") ;
        c5.setFont(new Font("Raleway",Font.BOLD,16));
        c5.setBounds(100,430,150,20); 
        c5.setBackground(Color.GRAY);
        c5.setForeground(Color.BLACK);
        add(c5); 
        
        c6 = new JCheckBox("E-Statement");
        c6.setFont(new Font("Raleway",Font.BOLD,16));
        c6.setBounds(260,430,200,20); 
        c6.setBackground(Color.GRAY);
        c6.setForeground(Color.BLACK);
        add(c6);  
        
        c7 = new JCheckBox("I here by declare that all mentioned declared above are genuine"); 
        c7.setFont(new Font("Raleway",Font.BOLD,16));
        c7.setBounds(100,460,800,20); 
        c7.setBackground(Color.GRAY);
        c7.setForeground(Color.BLACK);
        c7.addActionListener(this);
        add(c7); 
        
        back = new JButton("Back"); 
        back.setBackground(Color.BLACK); 
        back.setForeground(Color.WHITE); 
        back.setBounds(100,500,100,30);
        back.addActionListener(this);
        add(back);
        
        next = new JButton("Next"); 
        next.setBackground(Color.BLACK); 
        next.setForeground(Color.WHITE);
        next.addActionListener(this); 
        next.setBounds(400,500,100,30); 
        next.setEnabled(false);
        add(next);
        
        cancel = new JButton("Cancel"); 
        cancel.setBackground(Color.BLACK); 
        cancel.setForeground(Color.WHITE); 
        cancel.addActionListener(this); 
        cancel.setBounds(250,500,100,30);  
        add(cancel);  
        
        setSize(800,600); 
        setLocation(200,20); 
        setVisible(true); 
        getContentPane().setBackground(Color.GRAY);
    }
    
    public static void main(String[] args){
        new SignUpThree("");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == c7){
            if(c7.isSelected()){
                next.setEnabled(true);
            }else{
                next.setEnabled(false);
            } 
        }
        
        if(e.getSource() == back){
            setVisible(false);
            new SignUpTwo(formNo); 
        } else if(e.getSource() == cancel){
            setVisible(false);
} else if(e.getSource() == next){
            
            String accountType = ""; 
        
            if(r1.isSelected()){
                accountType += "Savings";
            }else if(r2.isSelected()){
                accountType += "CurrentAccount";
            }
            
            String cardNumber = ""; 
            Random random = new Random(); 
            long cardLongVariable = Math.abs(random.nextLong() % 90000000L)+5046343200000000L;
            cardNumber += cardLongVariable; 
            
            String pinNumber = ""; 
            long pinLongVariable = Math.abs(random.nextLong() % 900000L) + 100000L;
            pinNumber += pinLongVariable; 
            
            StringBuilder facility = new StringBuilder(""); 
            
            if(c1.isSelected()){
                 facility.append("ATM Card,");
            }
            if(c2.isSelected()){
                facility.append("Internet Banking,");
            }
            if(c3.isSelected()){
                facility.append("Mobile Banking,");
            }
            if(c4.isSelected()){
                facility.append("Email & SMS Alerts,");
            }
            if(c5.isSelected()){
                facility.append("Cheque Book,");
            }
            if(c6.isSelected()){
                facility.append("E-Statement");
            }
            
            if(facility.length() > 0 && facility.charAt(facility.length()-1) == ','){
                facility.deleteCharAt(facility.length()-1); 
            }
            
            
            String initialBalance = "500";
            try {
                Conn c = new Conn();
                String incomeQuery = "select income from additional where formno = '" + formNo + "'";
                java.sql.ResultSet rs = c.s.executeQuery(incomeQuery);
                if(rs.next()){
                    String dbIncome = rs.getString("income");
                    if(dbIncome != null && !dbIncome.equals("--")) {
                        initialBalance = dbIncome.replace(",", "");
                    }
                }
                c.s.close();
                c.close();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
            // -------------------------------------------------------------

            try{ 
                if(accountType.equals("")){
                   throw new Exception("Account Type Cannot be null"); 
                }else if(cardNumber.equals("")){
                   throw new Exception("Card Number Cannot Be Null");  
                }else if(pinNumber.equals("")){
                   throw new Exception("pinNumber Cannot Be Null");   
                }else if(facility.length() == 0){ 
                    throw new Exception("Facility Cannot Be Null");   
                 }
                
                String query1 = "insert into accountdetails (formNo, accountType, accountNumber, pinNumber, serviceRequired) values('" + formNo + "', '" + accountType + "', '" + cardNumber + "', '" + pinNumber + "', '" + facility.toString() + "')";
                
                String query2 = "insert into bankaccount (accountNumber, pinNumber, balance, pinChanged) values('" + cardNumber + "', '" + pinNumber + "', '" + initialBalance + "', 0)";
                
                Conn connection = new Conn();  
                connection.s.executeUpdate(query1); 
                connection.s.executeUpdate(query2);     
                connection.s.close(); 
                connection.close(); 
                
                JOptionPane.showMessageDialog(null,"Card Number: "+cardNumber+"\nPIN Number: "+pinNumber+"\nInitial Balance: "+initialBalance); 
                System.out.println("Data persisted successfully..."); 
                
                setVisible(false); 
                new ChangePin(cardNumber, true); 
            }catch(Exception ex){
                JOptionPane.showMessageDialog(null, ex.getMessage());
            }
        }
    }
}