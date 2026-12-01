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
        
        MyInteger integer = new MyInteger(5);
        MyInteger evenInteger = new MyInteger(2);
        MyInteger oddInteger = new MyInteger(3);
        MyInteger primeInteger = new MyInteger(5);
        
        System.out.println("Value of integer is: " + integer.GetValue()
            + "\nIs even: " + integer.isEven() 
            + "\nIs odd: " + integer.isOdd() 
            + "\nIs prime: " + integer.isPrime());
        
        System.out.println("Value of evenInteger is: " + evenInteger.GetValue()
            + "\nIs even: " + evenInteger.isEven() 
            + "\nIs odd: " + evenInteger.isOdd() 
            + "\nIs prime: " + evenInteger.isPrime());
        
        System.out.println("Value of oddInteger is: " + oddInteger.GetValue()
            + "\nIs even: " + oddInteger.isEven() 
            + "\nIs odd: " + oddInteger.isOdd() 
            + "\nIs prime: " + oddInteger.isPrime());
        
        System.out.println("Value of primeInteger is: " + primeInteger.GetValue()
            + "\nIs even: " + primeInteger.isEven() 
            + "\nIs odd: " + primeInteger.isOdd() 
            + "\nIs prime: " + primeInteger.isPrime());
        
        System.out.println("31 even: " + MyInteger.isEven(31));
        System.out.println("31 odd: " + MyInteger.isOdd(31));
        System.out.println("31 prime: " + MyInteger.isPrime(31));
        System.out.println("primeInteger even: " + MyInteger.isEven(primeInteger));
        System.out.println("primeInteger odd: " + MyInteger.isOdd(primeInteger));
        System.out.println("primeInteger prime: " + MyInteger.isPrime(primeInteger));
        
        System.out.println("evenInteger and 31 equal? " + evenInteger.equals(31));
        System.out.println("evenInteger and 2 equal? " + evenInteger.equals(2));
        System.out.println("integer and oddInteger equal? " + integer.equals(oddInteger));
        System.out.println("integer and primeInteger equal? " + integer.equals(primeInteger));
        
        System.out.println(MyInteger.parseInt(new char[]{'1', '5', '9'}).GetValue());
        System.out.println(MyInteger.parseInt("1002654").GetValue());
    }
    
}
