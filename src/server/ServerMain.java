package server;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class ServerMain {
    public static void main(String[] args) {
        try {
            Registry registry = LocateRegistry.createRegistry(1099);
            BankServer server = new BankServer();
            registry.rebind("BankService", server);
            System.out.println("Bank RMI Server is Running successfully...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}