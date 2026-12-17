package server;

import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;
import java.sql.ResultSet;
import java.util.Vector;
import java.time.LocalDateTime;

public class BankServer extends UnicastRemoteObject implements BankInterface {
    
    public BankServer() throws RemoteException {
        super();
    }

    @Override
    public boolean validateLogin(String accountNumber, String pinNumber) throws RemoteException {
        try {
            Conn conn = new Conn();
            String query = "select * from bankAccount where accountNumber = '" + accountNumber + "' AND pinNumber = '" + pinNumber + "'";
            ResultSet rs = conn.s.executeQuery(query);
            if(rs.next()){
                return true;
            }
        } catch(Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean changePin(String accountNumber, String newPin) throws RemoteException {
        try {
            Conn conn = new Conn();
            String query = "update bankAccount set pinNumber = '" + newPin + "', pinChanged = true where accountNumber = '" + accountNumber + "'";
            int result = conn.s.executeUpdate(query);
            return result > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    
    @Override
    public boolean isPinChanged(String accountNumber) throws RemoteException {
        try {
            Conn conn = new Conn();
            String query = "select pinChanged from bankAccount where accountNumber = '" + accountNumber + "'";
            ResultSet rs = conn.s.executeQuery(query);
            if(rs.next()){
                return rs.getBoolean("pinChanged");
            }
        } catch(Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    
    @Override
    public double getBalance(String accountNumber) throws RemoteException {
        double balance = 0;
        try {
            Conn conn = new Conn();
            String query = "select balance from bankAccount where accountNumber = '" + accountNumber + "'";
            ResultSet rs = conn.s.executeQuery(query);
            if(rs.next()){
                balance = rs.getDouble("balance");
            }
        } catch(Exception e) {
            e.printStackTrace();
        }
        return balance;
    }

    @Override
    public boolean transferMoney(String senderAccount, String receiverAccount, double amount) throws RemoteException {
        try {
            Conn conn = new Conn();
            String checkReceiver = "select * from bankAccount where accountNumber = '" + receiverAccount + "'";
            ResultSet rsRec = conn.s.executeQuery(checkReceiver);
            if (!rsRec.next()) throw new Exception("Receiver account not found!");
            
            String checkSender = "select balance from bankAccount where accountNumber = '" + senderAccount + "'";
            ResultSet rsSend = conn.s.executeQuery(checkSender);
            
            if (rsSend.next()) {
                double senderBal = rsSend.getDouble("balance");
                if (senderBal - amount >= 500) {
                    conn.s.executeUpdate("update bankAccount set balance = balance - " + amount + " where accountNumber = '" + senderAccount + "'");
                    conn.s.executeUpdate("update bankAccount set balance = balance + " + amount + " where accountNumber = '" + receiverAccount + "'");
                    
                    String senderName = getAccountHolderName(senderAccount);
                    
                    String receiverName = getAccountHolderName(receiverAccount);
                    
                    LocalDateTime datetime = LocalDateTime.now();
                    
                    conn.s.executeUpdate("insert into history (accountNumber, amount, transactionTime, sender_name) values('" + senderAccount + "','-" + amount + " Transfer','" + datetime + "','" + receiverName + "')");
                    
                    conn.s.executeUpdate("insert into history (accountNumber, amount, transactionTime, sender_name) values('" + receiverAccount + "','+" + amount + " Transfer','" + datetime + "','" + senderName + "')");
                    
                    conn.s.close();
                    conn.c.close();
                    return true;
                } else {
                    throw new Exception("Insufficient Funds!");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            throw new RemoteException(e.getMessage());
        }
        return false;
    }

    @Override
    public boolean withdrawMoney(String accountNumber, double amount) throws RemoteException {
        try {
            Conn conn = new Conn();
            ResultSet rs = conn.s.executeQuery("select balance from bankAccount where accountNumber = '" + accountNumber + "'");
            if(rs.next()){
                if(rs.getDouble("balance") - amount >= 500){
                    conn.s.executeUpdate("update bankAccount set balance = balance - " + amount + " where accountNumber = '" + accountNumber + "'");
                    conn.s.executeUpdate("insert into history (accountNumber, amount, transactionTime, sender_name) values('" + accountNumber + "','-" + amount + " Withdrawal','" + LocalDateTime.now() + "','')");
                    conn.s.close();
                    conn.c.close();
                    return true;
                }
            }
        } catch(Exception e) { e.printStackTrace(); }
        return false;
    }

    @Override
    public boolean fastCashWithdraw(String accountNumber, String amountStr) throws RemoteException {
        try {
            Conn conn = new Conn();
            ResultSet rs = conn.s.executeQuery("select balance from bankAccount where accountNumber = '" + accountNumber + "'");
            if(rs.next()){
                long bal = Long.parseLong(rs.getString("balance"));
                long amt = Long.parseLong(amountStr);
                if(bal - amt >= 500){
                    conn.s.executeUpdate("update bankAccount set balance = " + (bal - amt) + " where accountNumber = '" + accountNumber + "'");
                    conn.s.executeUpdate("insert into history (accountNumber, amount, transactionTime, sender_name) values('" + accountNumber + "','-" + amt + " FastCash','" + LocalDateTime.now() + "','')");
                    return true;
                }
            }
        } catch(Exception e) { throw new RemoteException(e.getMessage()); }
        return false;
    }
    
    
    @Override
    public String getAccountHolderName(String accountNumber) throws RemoteException {
        String name = "";
        try {
            Conn c = new Conn();
            String query = "SELECT signup.name FROM signup JOIN accountdetails ON signup.formNo = accountdetails.formNo WHERE accountdetails.accountNumber = '" + accountNumber + "'";
            ResultSet rs = c.s.executeQuery(query);
            if (rs.next()) {
                name = rs.getString("name");
            }
        } catch (Exception e) {
            System.out.println("Error fetching name: " + e.getMessage());
            e.printStackTrace();
        }
        return name;
    }
    
    @Override
    public Vector<String> getMiniStatement(String accountNumber) throws RemoteException {
        Vector<String> transactions = new Vector<>();
        try {
            Conn conn = new Conn();
            ResultSet rs = conn.s.executeQuery("select * from history where accountNumber = '" + accountNumber + "' order by transactionTime desc limit 5");
            while (rs.next()) {
                String time = rs.getString("transactionTime");
                String amountInfo = rs.getString("amount");
                String senderName = rs.getString("sender_name"); 
                String type = "Transaction";
                String displayAmount = amountInfo;

                if (amountInfo.contains("Transfer")) {
                    type = "Transfer";
                    displayAmount = amountInfo.replace(" Transfer", "");
                    
                    if (senderName != null && !senderName.trim().isEmpty()) {
                        displayAmount += " (" + senderName + ")";
                    }
                } else if (amountInfo.contains("FastCash")) {
                    type = "Fast Cash";
                    displayAmount = amountInfo.replace(" FastCash", "");
                } else if (amountInfo.contains("Withdrawal")) {
                    type = "Withdrawal";
                    displayAmount = amountInfo.replace(" Withdrawal", "");
                } else {
                    type = "Deposit";
                    displayAmount = amountInfo.replace(" Deposit", "");
                }
                
                transactions.add(time + "&nbsp;&nbsp;&nbsp;&nbsp;" + displayAmount + "&nbsp;&nbsp;&nbsp;&nbsp;" + type);
            }
        } catch (Exception e) { e.printStackTrace(); }
        return transactions;
    }
}