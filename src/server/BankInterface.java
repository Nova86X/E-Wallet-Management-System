package server;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.Vector;

public interface BankInterface extends Remote {

	boolean validateLogin(String accountNumber, String pinNumber) throws RemoteException;
    
	double getBalance(String accountNumber) throws RemoteException;
    
    boolean transferMoney(String senderAccount, String receiverAccount, double amount) throws RemoteException;
    
    boolean withdrawMoney(String accountNumber, double amount) throws RemoteException;
    
    boolean fastCashWithdraw(String accountNumber, String amountStr) throws RemoteException;
    
    Vector<String> getMiniStatement(String accountNumber) throws RemoteException;
    
    boolean isPinChanged(String accountNumber) throws java.rmi.RemoteException;
    
    boolean changePin(String accountNumber, String newPin) throws java.rmi.RemoteException;

	String getAccountHolderName(String accountNumber) throws RemoteException;
}