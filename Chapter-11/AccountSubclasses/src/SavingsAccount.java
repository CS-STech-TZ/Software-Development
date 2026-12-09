/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author treyd
 */
public class SavingsAccount extends Account {
    
    public SavingsAccount() {}
    
    public SavingsAccount(int id, double balance) {
        super(id, balance);
    }
    
    @Override
    public void withdraw(double amount) {
        if (amount <= GetBalance()) {
            SetBalance(GetBalance() - amount);
        }
        else {
           System.out.println(amount + " could not be withdrawn from this savings account as it exceeded the account balance of " + GetBalance()); 
        }
    }
    
    @Override
    public String toString() {
        return "Savings " + super.toString();
    }
    
}
