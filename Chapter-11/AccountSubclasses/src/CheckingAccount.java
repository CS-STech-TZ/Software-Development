/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author treyd
 */
public class CheckingAccount extends Account {
    
    private double overdraftLimit = 0;
    
    public CheckingAccount() {}
    
    public CheckingAccount(double overdraftLimit) {
        this.overdraftLimit = overdraftLimit;
    }
    
    public CheckingAccount(int id, double balance, double overdraftLimit) {
        super(id, balance);
        this.overdraftLimit = overdraftLimit;
    }
    
    public void SetOverdraftLimit(double overdraftLimit) {
        this.overdraftLimit = overdraftLimit;
    }
    
    public double GetOverdraftLimit() {
        return overdraftLimit;
    }
    
    @Override
    public void withdraw(double amount) {
        if (amount <= GetBalance() + overdraftLimit) {
            SetBalance(GetBalance() - amount);
        }
        else {
           System.out.println(amount + " could not be withdrawn from this checking account as it exceeded the withdrawal limit of " + (GetBalance() + overdraftLimit)); 
        }
    }
    
    @Override
    public String toString() {
        return "Checking " + super.toString() + " Overdraft Limit " + overdraftLimit;
    }
    
}
