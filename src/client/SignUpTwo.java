package client;

import server.BankInterface;
import server.Conn;

import javax.swing.*; 
import java.awt.*;
import java.awt.event.*;
import java.util.*;  

public class SignUpTwo extends JFrame implements ActionListener{ 
    JTextField nrcTextField, nrcTextField1, panTextField; 
    JButton next, back; 
    JComboBox incomeComboBox, educationComboBox, occupationComboBox, nrcComboBox, nrcComboBox1;
    JRadioButton yes1, yes2, no1, no2;
    String formNumber = null;
    
    SignUpTwo(String formno){ 
        formNumber = formno;
        setLayout(null);
        
        JLabel additionalDetails = new JLabel("Additional Details"); 
        additionalDetails.setFont(new Font("Raleway",Font.ITALIC,26)); 
        additionalDetails.setBounds(260,60,400,40);  
        additionalDetails.setForeground(Color.BLACK);
        add(additionalDetails);
        
        JLabel incomeLabel = new JLabel("Income:"); 
        incomeLabel.setFont(new Font("Raleway",Font.BOLD,20)); 
        incomeLabel.setBounds(140,170,150,25);  
        incomeLabel.setForeground(Color.BLACK);
        add(incomeLabel); 
        
        String[] incomeOptions = {"--","10,000","30,000","50,000","100,000","150,000","500,000","800,000","Upto 10,00,000"};
        incomeComboBox = new JComboBox(incomeOptions);
        incomeComboBox.setFont(new Font("Raleway",Font.PLAIN,14));
        incomeComboBox.setBounds(300,170,300,25);
        incomeComboBox.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, Color.GRAY));
        incomeComboBox.setBackground(Color.WHITE); 
        add(incomeComboBox);
        
        JLabel educationLabel = new JLabel("Educational"); 
        educationLabel.setFont(new Font("Raleway",Font.BOLD,20)); 
        educationLabel.setBounds(140,215,150,25);
        educationLabel.setForeground(Color.BLACK);
        add(educationLabel);
        
        JLabel qualificationLabel = new JLabel("Qualification:"); 
        qualificationLabel.setFont(new Font("Raleway",Font.BOLD,20)); 
        qualificationLabel.setBounds(140,240,150,25); 
        qualificationLabel.setForeground(Color.BLACK);
        add(qualificationLabel);
        
        String[] educationOptions = {"--","UnderGraduate","Graduate","Post-Graduate","Doctrate","Others"};
        educationComboBox = new JComboBox(educationOptions);
        educationComboBox.setBounds(300,240,300,25); 
        educationComboBox.setBackground(Color.WHITE);
        add(educationComboBox); 
        
        JLabel occupationLabel = new JLabel("Occupation:"); 
        occupationLabel.setFont(new Font("Raleway",Font.BOLD,20)); 
        occupationLabel.setBounds(140,305,150,25);  
        occupationLabel.setForeground(Color.BLACK);
        add(occupationLabel);
        
        String[] occupationOptions = {"--","Student","Employed","Unemployed","Farmer","Others"};
        occupationComboBox = new JComboBox(occupationOptions);
        occupationComboBox.setBounds(300,305,300,25); 
        occupationComboBox.setBackground(Color.WHITE);
        add(occupationComboBox); 
        
        JLabel nrcLabel = new JLabel("NRC Number:"); 
        nrcLabel.setFont(new Font("Raleway",Font.BOLD,20)); 
        nrcLabel.setBounds(140,350,150,25);
        nrcLabel.setForeground(Color.BLACK);
        add(nrcLabel); 
        
        String[] nrcOptions = {"--","၁/","၂/","၃/","၄/","၅/","၆/","၇/","၈/","၉/","၁၀/","၁၁/","၁၂/","၁၃/","၁၄/"};
        nrcComboBox = new JComboBox(nrcOptions);
        nrcComboBox.setBounds(300,350,50,25); 
        nrcComboBox.setBackground(Color.WHITE);
        add(nrcComboBox);
        
        nrcTextField = new JTextField(); 
        nrcTextField.setFont(new Font("Raleway",Font.BOLD,14));
        nrcTextField.setBounds(350, 350, 80, 25); 
        nrcTextField.setBorder(BorderFactory.createMatteBorder(1,1,1,1,Color.GRAY));
        add(nrcTextField);
        
        String[] nrcOptions1 = {"--","(နိုင်)","(ဧည့်)","(ပြု)","(ယာယီ)"};
        nrcComboBox1 = new JComboBox(nrcOptions1);
        nrcComboBox1.setBounds(430,350,70,25); 
        nrcComboBox1.setBackground(Color.WHITE);
        add(nrcComboBox1);
        
        nrcTextField1 = new JTextField(); 
        nrcTextField1.setFont(new Font("Raleway",Font.BOLD,14));
        nrcTextField1.setBounds(500, 350, 100, 25); 
        nrcTextField1.setBorder(BorderFactory.createMatteBorder(1,1,1,1,Color.GRAY));
        add(nrcTextField1);
        
        JLabel seniorCitizenLabel = new JLabel("Senior Citizen:"); 
        seniorCitizenLabel.setFont(new Font("Raleway",Font.BOLD,20)); 
        seniorCitizenLabel.setBounds(140,395,150,25); 
        seniorCitizenLabel.setForeground(Color.BLACK);
        add(seniorCitizenLabel); 
        
        yes1 = new JRadioButton("YES"); 
        yes1.setFont(new Font("Raleway",Font.BOLD,16));
        yes1.setBounds(300, 395, 100, 25);
        yes1.setForeground(Color.BLACK);
        yes1.setBackground(Color.GRAY);
        add(yes1);
        
        no1 = new JRadioButton("NO");
        no1.setFont(new Font("Raleway",Font.BOLD,16));
        no1.setBounds(450, 395, 100, 25);
        no1.setForeground(Color.BLACK);
        no1.setBackground(Color.GRAY);
        add(no1); 
        
        ButtonGroup seniorCitizenGroupButton = new ButtonGroup(); 
        seniorCitizenGroupButton.add(no1); 
        seniorCitizenGroupButton.add(yes1);
        
        JLabel existingAccountLabel = new JLabel("Existing A/c:"); 
        existingAccountLabel.setFont(new Font("Raleway",Font.BOLD,20)); 
        existingAccountLabel.setBounds(140,435,150,25); 
        existingAccountLabel.setForeground(Color.BLACK);
        add(existingAccountLabel);
        
        yes2 = new JRadioButton("YES"); 
        yes2.setFont(new Font("Raleway",Font.BOLD,16));
        yes2.setBounds(300, 435, 100, 25);
        yes2.setForeground(Color.BLACK);
        yes2.setBackground(Color.GRAY);
        add(yes2);
        
        no2 = new JRadioButton("NO");
        no2.setFont(new Font("Raleway",Font.BOLD,16));
        no2.setBounds(450, 435, 100, 25);
        no2.setForeground(Color.BLACK);
        no2.setBackground(Color.GRAY);
        add(no2); 
        
        ButtonGroup existingAccountGroupButton = new ButtonGroup(); 
        existingAccountGroupButton.add(no2); 
        existingAccountGroupButton.add(yes2);
        
        back = new JButton("Back"); 
        back.setBackground(Color.BLACK); 
        back.setForeground(Color.WHITE); 
        back.setBounds(300,535,100,40);
        back.addActionListener(this);
        add(back);
        
        next = new JButton("Next"); 
        next.setBackground(Color.BLACK); 
        next.setForeground(Color.WHITE); 
        next.setBounds(500,535,100,40);
        next.addActionListener(this);
        add(next);
        
        getContentPane().setBackground(Color.GRAY);
        setSize(790,800); 
        setLocation(350,0); 
        setVisible(true);
        
        if(formno != null && !formno.equals("")){
            loadDataFromDatabase(formno);
        }
        
    }
    
    
    public void loadDataFromDatabase(String formno) {
        try {
            Conn c = new Conn();
            String query = "select * from additional where formno = '" + formno + "'";
            java.sql.ResultSet rs = c.s.executeQuery(query);
            if(rs.next()){
                incomeComboBox.setSelectedItem(rs.getString("income"));
                educationComboBox.setSelectedItem(rs.getString("education"));
                occupationComboBox.setSelectedItem(rs.getString("occupation"));
                nrcComboBox.setSelectedItem(rs.getString("nrc"));
                nrcTextField.setText(rs.getString("nrcNo"));
                nrcComboBox1.setSelectedItem(rs.getString("nrc1"));
                nrcTextField1.setText(rs.getString("nrcNo1"));
                
                String sc = rs.getString("seniorCitizen");
                if("YES".equals(sc)) yes1.setSelected(true);
                else if("NO".equals(sc)) no1.setSelected(true);
                
                String ea = rs.getString("existingAccount");
                if("YES".equals(ea)) yes2.setSelected(true);
                else if("NO".equals(ea)) no2.setSelected(true);
            }
            c.s.close();
            c.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    
    public static void main(String[] args) {
        new SignUpTwo("");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
    	if(e.getSource() == back){
            setVisible(false);
            new Signup(formNumber); 
        } else if(e.getSource() == next){
            String income  = (String)incomeComboBox.getSelectedItem();
            String education = (String)educationComboBox.getSelectedItem(); 
            String occupation = (String)occupationComboBox.getSelectedItem(); 
            String nrc = (String)nrcComboBox.getSelectedItem();
            String nrc1 = (String)nrcComboBox1.getSelectedItem();
            String nrcNo = nrcTextField.getText(); 
            String nrcNo1 = nrcTextField1.getText();
            
            String seniorCitizen = ""; 
            if(yes1.isSelected()){
                seniorCitizen = "YES";
            }else if(no1.isSelected()){
                seniorCitizen = "NO";
            } 
            
            String existingAccount = ""; 
            if(yes2.isSelected()){
                existingAccount = "YES";
            }else if(no2.isSelected()){
                existingAccount = "NO";
            }
            
            try{
                if(income.equals("--")){
                    throw new Exception("Income is mandatory"); 
                }
                
                if(education.equals("--")){
                    throw new Exception("Education cannot be null"); 
                }
                
                if(occupation.equals("--")){
                    throw new Exception("Occupation cannot be null");
                }
                
                if(nrc.equals("--")){
                    throw new Exception("NRC prefix cannot be null");
                }
                
                if(nrcNo.equals("")){
                    throw new Exception("NRC number cannot be null");
                }
                
                if(nrc1.equals("--")){
                    throw new Exception("NRC type cannot be null");
                }

                if(nrcNo1.equals("")){
                    throw new Exception("NRC township number cannot be null");
                }
                
                if(seniorCitizen.equals("")){
                    throw new Exception("Senior citizen not selected.");
                }
                
                if(existingAccount.equals("")){
                    throw new Exception("Existing account not selected.");
                }
                
                Conn c = new Conn();
                String query = "insert into additional values('" +formNumber+"','"+income+"','"+education+"','"+occupation+"','"+nrc+"','"+nrcNo+"','"+nrc1+"','"+nrcNo1+"','"+seniorCitizen+"','"+existingAccount+"') " +
                               "ON DUPLICATE KEY UPDATE income='"+income+"', education='"+education+"', occupation='"+occupation+"', nrc='"+nrc+"', nrcNo='"+nrcNo+"', nrc1='"+nrc1+"', nrcNo1='"+nrcNo1+"', seniorCitizen='"+seniorCitizen+"', existingAccount='"+existingAccount+"'";
                c.s.executeUpdate(query);
                JOptionPane.showMessageDialog(null, "Additional Details persisted successfully...");  
                c.s.close(); 
                c.close();
                setVisible(false);  
                new SignUpThree(formNumber);
            }catch(Exception ex){
                JOptionPane.showMessageDialog(null, ex.getMessage());
            }
        }
    }
}