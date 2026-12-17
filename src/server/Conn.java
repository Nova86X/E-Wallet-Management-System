package server;

import java.sql.*; 
import java.util.logging.Level;
import java.util.logging.Logger;

public class Conn {
    public Connection c;
    public Statement s;
    public Conn(){
        try{
        	
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            String url = "jdbc:mysql://localhost:3307/bank1"; 
            c = DriverManager.getConnection(url, "root", "root"); 
            s = c.createStatement();
            
        }catch(Exception e){
            System.out.println(e.getMessage()); 
            e.printStackTrace();
        }
    } 
    
    public void close(){ 
        try {
            if(c != null) c.close();
        } catch (SQLException ex) {
            Logger.getLogger(Conn.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}