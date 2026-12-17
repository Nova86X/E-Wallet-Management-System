package client;

import server.BankInterface;
import server.Conn;

import com.toedter.calendar.JCalendar;
import javax.swing.*; 
import java.awt.*;
import java.util.Random;  
import java.util.*; 
import com.toedter.calendar.JDateChooser;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Signup extends JFrame implements ActionListener{ 
    JTextField nameTextField,fnameTextField,mnameTextField,emailTextField,addressTextField,cityTextField,phoneTextField,pinTextField; 
    JButton next,back; 
    JDateChooser dateChoser;
    JRadioButton male,female,married,unmarried,other;
    long random;

    Signup(){ 
        this("");
    }

    Signup(String existingFormNo){ 
        Random rand  = new Random(); 
        
        if(existingFormNo.equals("")){
            random = Math.abs(rand.nextLong()%9000L) + 1000L;
        } else {
            random = Long.parseLong(existingFormNo);
        }
        
        setLayout(null);
        
        JLabel formno = new JLabel("           FORM NO " + random); 
        formno.setFont(new Font("Raleway",Font.BOLD,38));
        formno.setForeground(Color.BLACK);
        formno.setBounds(140,20,600,40);  
        add(formno);
        
        JLabel personalDetails = new JLabel("Personal Details"); 
        personalDetails.setFont(new Font("Raleway",Font.ITALIC,22)); 
        personalDetails.setForeground(Color.BLACK);
        personalDetails.setBounds(280,50,400,40);  
        add(personalDetails);
        
        JLabel name = new JLabel("Name:"); 
        name.setFont(new Font("Raleway",Font.BOLD,20)); 
        name.setForeground(Color.BLACK);
        name.setBounds(140,85,100,40);  
        add(name); 
        
        nameTextField = new JTextField(); 
        nameTextField.setFont(new Font("Raleway",Font.BOLD,14));
        nameTextField.setBounds(300, 85, 300, 40);
        add(nameTextField);
        
        JLabel fname = new JLabel("Father's name:"); 
        fname.setFont(new Font("Raleway",Font.BOLD,20)); 
        fname.setForeground(Color.BLACK);
        fname.setBounds(140,140,150,40);  
        add(fname); 
        
        fnameTextField = new JTextField(); 
        fnameTextField.setFont(new Font("Raleway",Font.BOLD,14));
        fnameTextField.setBounds(300, 140, 300, 40);
        add(fnameTextField);
        
        JLabel mname = new JLabel("Mother's name:"); 
        mname.setFont(new Font("Raleway",Font.BOLD,20));
        mname.setForeground(Color.BLACK);
        mname.setBounds(140,190,200,40);  
        add(mname); 
        
        mnameTextField = new JTextField(); 
        mnameTextField.setFont(new Font("Raleway",Font.BOLD,14));
        mnameTextField.setBounds(300, 190, 300, 40);
        add(mnameTextField);
        
        JLabel gender = new JLabel("Gender:"); 
        gender.setFont(new Font("Raleway",Font.BOLD,20)); 
        gender.setForeground(Color.BLACK);
        gender.setBounds(140,240,100,40);  
        add(gender);
        
        male = new JRadioButton("Male");
        male.setFont(new Font("Raleway",Font.BOLD,16));
        male.setBounds(300,240,100,40); 
        male.setBackground(Color.GRAY);
        male.setForeground(Color.BLACK);
        add(male); 
        
        female = new JRadioButton("Female");
        female.setFont(new Font("Raleway",Font.BOLD,16));
        female.setBounds(450,240,100,40); 
        female.setBackground(Color.GRAY);
        female.setForeground(Color.BLACK);
        add(female); 
        
        ButtonGroup genderGroupButton = new ButtonGroup(); 
        genderGroupButton.add(male); 
        genderGroupButton.add(female); 
        
        JLabel dob = new JLabel("Date Of Birth:"); 
        dob.setFont(new Font("Raleway",Font.BOLD,20)); 
        dob.setBounds(140,290,300,40);
        dob.setForeground(Color.BLACK);
        add(dob); 
        
        dateChoser = new JDateChooser(); 
        dateChoser.setBounds(300,290,300,40);
        dateChoser.setForeground(Color.BLACK);
        add(dateChoser);
        
        JLabel email = new JLabel("Email:"); 
        email.setFont(new Font("Raleway",Font.BOLD,20));
        email.setForeground(Color.BLACK);
        email.setBounds(140,345,150,40);  
        add(email);
        
        emailTextField = new JTextField(); 
        emailTextField.setFont(new Font("Raleway",Font.BOLD,14));
        emailTextField.setBounds(300,345,300,40);
        add(emailTextField);
        
        JLabel maritalStatus = new JLabel("Marital Status:"); 
        maritalStatus.setFont(new Font("Raleway",Font.BOLD,20)); 
        maritalStatus.setForeground(Color.BLACK);
        maritalStatus.setBounds(140,390,150,40);  
        add(maritalStatus);
        
        married = new JRadioButton("Married"); 
        married.setFont(new Font("Raleway",Font.BOLD,16));
        married.setBounds(300, 390, 100, 40); 
        married.setBackground(Color.GRAY);
        married.setForeground(Color.BLACK);
        add(married); 
        
        unmarried = new JRadioButton("Unmarried");
        unmarried.setFont(new Font("Raleway",Font.BOLD,16));
        unmarried.setBounds(400, 390, 130, 40); 
        unmarried.setBackground(Color.GRAY);
        unmarried.setForeground(Color.BLACK);
        add(unmarried); 
        
        other = new JRadioButton("Others");
        other.setFont(new Font("Raleway",Font.BOLD,16));
        other.setBounds(530, 390, 100, 40); 
        other.setBackground(Color.GRAY);
        other.setForeground(Color.BLACK);
        add(other); 
        
        ButtonGroup marriedGroupButton = new ButtonGroup(); 
        marriedGroupButton.add(married); 
        marriedGroupButton.add(unmarried); 
        marriedGroupButton.add(other); 
        
        JLabel address = new JLabel("Address:"); 
        address.setFont(new Font("Raleway",Font.BOLD,20));
        address.setForeground(Color.BLACK);
        address.setBounds(140,435,150,40);  
        add(address); 
        
        addressTextField = new JTextField(); 
        addressTextField.setFont(new Font("Raleway",Font.BOLD,14));
        addressTextField.setBounds(300, 435, 300, 40);
        add(addressTextField);
        
        JLabel city = new JLabel("City:"); 
        city.setFont(new Font("Raleway",Font.BOLD,20)); 
        city.setForeground(Color.BLACK);
        city.setBounds(140,490,150,40);  
        add(city); 
        
        cityTextField = new JTextField(); 
        cityTextField.setFont(new Font("Raleway",Font.BOLD,14));
        cityTextField.setBounds(300, 490, 300, 40);
        add(cityTextField);
        
        JLabel phone = new JLabel("Phone No:"); 
        phone.setFont(new Font("Raleway",Font.BOLD,20)); 
        phone.setForeground(Color.BLACK);
        phone.setBounds(140,550,150,40);  
        add(phone);
        
        phoneTextField = new JTextField(); 
        phoneTextField.setFont(new Font("Raleway",Font.BOLD,14));
        phoneTextField.setBounds(300, 550, 300, 40);
        add(phoneTextField);
        
        JLabel pincode = new JLabel("PinCode:"); 
        pincode.setFont(new Font("Raleway",Font.BOLD,20)); 
        pincode.setForeground(Color.BLACK);
        pincode.setBounds(140,610,150,40);  
        add(pincode);
        
        pinTextField = new JTextField(); 
        pinTextField.setFont(new Font("Raleway",Font.BOLD,14));
        pinTextField.setBounds(300, 610, 300, 40);
        add(pinTextField);
        
        back = new JButton("Back"); 
        back.setBackground(Color.BLACK); 
        back.setForeground(Color.WHITE); 
        back.setBounds(300,660,100,40);
        back.addActionListener(this);
        add(back);
        
        next = new JButton("Next"); 
        next.setBackground(Color.BLACK); 
        next.setForeground(Color.WHITE); 
        next.setBounds(500,660,100,40);
        next.addActionListener(this);
        add(next);
        
        if(!existingFormNo.equals("")){
            loadDataFromDatabase(existingFormNo);
        }
        
        getContentPane().setBackground(Color.GRAY);
        setSize(790,800); 
        setLocation(350,0); 
        setVisible(true);
    }

    public void loadDataFromDatabase(String formno) {
        try {
            Conn c = new Conn();
            String query = "select * from signup where formno = '" + formno + "'";
            ResultSet rs = c.s.executeQuery(query);
            if(rs.next()){
                nameTextField.setText(rs.getString("name"));
                fnameTextField.setText(rs.getString("fname"));
                mnameTextField.setText(rs.getString("mname"));
                emailTextField.setText(rs.getString("email"));
                addressTextField.setText(rs.getString("address"));
                cityTextField.setText(rs.getString("city"));
                phoneTextField.setText(rs.getString("phone"));
                pinTextField.setText(rs.getString("pincode"));
                
                String g = rs.getString("gender");
                if("Male".equals(g)) male.setSelected(true);
                else if("Female".equals(g)) female.setSelected(true);
                
                String m = rs.getString("maritalStatus");
                if("Married".equals(m)) married.setSelected(true);
                else if("Unmarried".equals(m)) unmarried.setSelected(true);
                else if("Other".equals(m)) other.setSelected(true);
            }
            c.s.close();
            c.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new Signup();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == back){
            setVisible(false);
            new Login(); 
        } else if(e.getSource() == next){
            String formno = "" + random;
            String name = nameTextField.getText(); 
            String fname = fnameTextField.getText();
            String mname = mnameTextField.getText();
            
            java.util.Date selectedDate = dateChoser.getDate();
            String dob = "";
            if (selectedDate != null) {
                java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy-MM-dd");
                dob = sdf.format(selectedDate);
            }
            
            String gender = null; 
            
            if(male.isSelected()){
                gender = "Male"; 
            }else if(female.isSelected()){
                gender = "Female"; 
            }
            
            String email = emailTextField.getText(); 
            
            String maritalStatus = null; 
            
            if(married.isSelected()){
                maritalStatus = "Married";
            }else if(unmarried.isSelected()){
                maritalStatus = "Unmarried";
            }else if(other.isSelected()){
                maritalStatus = "Other";
            }
            
            String address = addressTextField.getText(); 
            String city = cityTextField.getText(); 
            String phone = phoneTextField.getText();
            String pincode = pinTextField.getText();
            
            try{
                if(name.equals("")){
                    throw new Exception("Name is required");
                }
                
                if(fname.equals("")){
                    throw new Exception("Father name cannot be null"); 
                }
                
                if(mname.equals("")){
                    throw new Exception("Mother name cannot be null"); 
                }
                
                if(gender == null){
                    throw new Exception("Gender is not selected"); 
                }
                
                if(selectedDate == null){
                    throw new Exception("Date of Birth required"); 
                } else {
                    Calendar dobCal = Calendar.getInstance();
                    dobCal.setTime(selectedDate);
                    
                    Calendar today = Calendar.getInstance();
                    
                    int age = today.get(Calendar.YEAR) - dobCal.get(Calendar.YEAR);
                    
                    if (today.get(Calendar.MONTH) < dobCal.get(Calendar.MONTH) || 
                       (today.get(Calendar.MONTH) == dobCal.get(Calendar.MONTH) && today.get(Calendar.DAY_OF_MONTH) < dobCal.get(Calendar.DAY_OF_MONTH))) {
                        age--;
                    }
                    
                    if (age < 18) {
                        throw new Exception("You must be at least 18 years old to open a bank account.");
                    }
                }
                
                if(email.equals("")){
                    throw new Exception("Enter your email");
                }
                
                if(maritalStatus == null){
                    throw new Exception("Please select your marital status");
                }
                
                if(address.equals("")){
                    throw new Exception("Address field cannot be null");
                }
                
                if(city.equals("")){
                    throw new Exception("City field cannot be null");
                }
                
                if(phone.equals("")){
                    throw new Exception("Phone field cannot be null");
                } else if(!phone.startsWith("09") || (phone.length() != 11) || !phone.matches("\\d+")){
                    throw new Exception("Phone number must start with '09' and be 11 digits long");
                }
                
                if(pincode.equals("")){
                    throw new Exception("Pincode field cannot be null");
                }
                
                Conn c = new Conn();
                String query = "insert into signup values('" +formno+"','"+name+"','"+fname+"','"+mname+"','"+gender+"','"+dob+"','"+email+"','"+maritalStatus+"','"+address+"','"+city+"','"+phone+"','"+pincode+"') " +
                               "ON DUPLICATE KEY UPDATE name='"+name+"', fname='"+fname+"', mname='"+mname+"', gender='"+gender+"', dob='"+dob+"', email='"+email+"', maritalStatus='"+maritalStatus+"', address='"+address+"', city='"+city+"', phone='"+phone+"', pincode='"+pincode+"'";
                
                c.s.executeUpdate(query);
                JOptionPane.showMessageDialog(null, "Data persisted successfully...");  
                c.s.close(); 
                c.close();
                setVisible(false); 
                new SignUpTwo(formno);
            }catch(Exception ex){
                JOptionPane.showMessageDialog(null, ex.getMessage()); 
            }
        }
    }
}