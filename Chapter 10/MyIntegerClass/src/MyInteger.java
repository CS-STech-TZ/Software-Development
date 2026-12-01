/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author treyd
 */
public class MyInteger {
    
    private int value = 0;
    
    public MyInteger(int value) {
        this.value = value;
    }
    
    public int GetValue() {
        return value;
    }
    
    public boolean isEven() {
        return value % 2 == 0;
    }
    
    public boolean isOdd() {
        return value % 2 != 0;
    }
    
    public boolean isPrime() {
        for (int i = 2; i * i <= value; i++) {
            if (value % i == 0) {
                return false;
            }
        }
        
        return true;
    }
    
    public static boolean isEven(int value) {
        return value % 2 == 0;
    }
    
    public static boolean isOdd(int value) {
        return value % 2 != 0;
    }
    
    public static boolean isPrime(int value) {
        for (int i = 2; i * i <= value; i++) {
            if (value % i == 0) {
                return false;
            }
        }
        
        return true;
    }
    
    public static boolean isEven(MyInteger integer) {
        return integer.GetValue() % 2 == 0;
    }
    
    public static boolean isOdd(MyInteger integer) {
        return integer.GetValue() % 2 != 0;
    }
    
    public static boolean isPrime(MyInteger integer) {
        int value = integer.GetValue();
        
        for (int i = 2; i * i <= value; i++) {
            if (value % i == 0) {
                return false;
            }
        }
        
        return true;
    }
    
    public boolean equals(int value) {
        return this.value == value;
    }
    
    public boolean equals(MyInteger integer) {
        return integer.GetValue() == value;
    }
    
    public static MyInteger parseInt(char[] charArray) {
        return new MyInteger(Integer.parseInt(String.valueOf(charArray)));
    }
    
    public static MyInteger parseInt(String stringInt) {
        return new MyInteger(Integer.parseInt(stringInt));
    }
    
}
