/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author treyd
 */
import java.util.Scanner;

public class Main {
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        Account[] accounts = new Account[10];
        for (int i = 0; i < accounts.length; i++) {
            accounts[i] = new Account(i, 100);
        }
        
        selectId(input, accounts);
    }
    
    public static void selectId(Scanner input, Account[] accounts) {
        
        System.out.print("Enter an id (0-9): ");
        int id = input.nextInt();
        
        while (!(id >= 0 && id <= 9)) {
            System.out.println("\nNot a valid id");
            System.out.print("Enter an id (0-9): ");
            id = input.nextInt();
        }
        
        menu(input, accounts, id);
        
    }
    
    public static void menu(Scanner input, Account[] accounts, int id) {
        
        System.out.println("Main menu"
                + "\n1: check balance"
                + "\n2: withdraw"
                + "\n3: deposit"
                + "\n4: exit");
        System.out.print("Select an option: ");
        int selection = input.nextInt();
        
        switch (selection) {
            case 1:
                checkBalance(input, accounts, id);
                break;
            case 2:
                withdraw(input, accounts, id);
                break;
            case 3:
                deposit(input, accounts, id);
                break;
            case 4:
                System.out.print("\n");
                selectId(input, accounts);
                break;
            default:
                System.out.println("\nInvalid option");
                menu(input, accounts, id);
                break;
        }

    }
    
    public static void checkBalance(Scanner input, Account[] accounts, int id) {
        System.out.printf("Account %d balance: $%.2f\n\n", id, accounts[id].getBalance());
        menu(input, accounts, id);
    }
    
    public static void withdraw(Scanner input, Account[] accounts, int id) {
        System.out.print("Enter an amount to withdraw from account " + id + ": $");
        double amount = input.nextDouble();
        accounts[id].withdraw(amount);
        System.out.printf("$%.2f successfully withdrawn\n\n", amount);
        menu(input, accounts, id);
    }
    
    public static void deposit(Scanner input, Account[] accounts, int id) {
        System.out.print("Enter an amount to deposit to account " + id + ": $");
        double amount = input.nextDouble();
        accounts[id].deposit(amount);
        System.out.printf("$%.2f successfully deposited\n\n", amount);
        menu(input, accounts, id);
    }
    
}
