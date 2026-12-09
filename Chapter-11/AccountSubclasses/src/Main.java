/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author treyd
 */
public class Main {
    
    public static void main(String[] args) {
        
        Account acc = new Account();
        CheckingAccount checkAcc = new CheckingAccount();
        SavingsAccount saveAcc = new SavingsAccount();
        
        System.out.println(acc.toString());
        System.out.println(checkAcc.toString());
        System.out.println(saveAcc.toString());
        System.out.println("----------------------------------\n");
        
        acc.SetId(122586);
        acc.SetBalance(1000);
        checkAcc.SetId(156988797);
        checkAcc.SetBalance(1500);
        checkAcc.SetOverdraftLimit(500);
        saveAcc.SetId(154879785);
        saveAcc.SetBalance(2000);
        
        System.out.println(acc.toString());
        System.out.println(checkAcc.toString());
        System.out.println(saveAcc.toString());
        System.out.println("----------------------------------\n");
        
        acc.withdraw(500);
        checkAcc.withdraw(3000);
        checkAcc.withdraw(1700);
        saveAcc.withdraw(2100);
        saveAcc.withdraw(2000);
        
        System.out.print("\n");
        
        System.out.println(acc.toString());
        System.out.println(checkAcc.toString());
        System.out.println(saveAcc.toString());
        System.out.println("----------------------------------\n");
    }
    
}
