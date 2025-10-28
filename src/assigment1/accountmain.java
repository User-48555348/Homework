/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package assigment1;

/**
 *
 * @author hp
 */
public class accountmain {
     public static void main(String[] args) {
        
        account account1 = new account(500.0);
        account account2 = new account(-100.0); 

        System.out.println(account1.get());
        System.out.println(account2.get());

        account1.setDeposit(200.0);
        account2.setDeposit(150.0);

        account1.setDebit(100.0);
        account2.setDebit(200.0); 

        System.out.println(account1.get());
        System.out.println(account2.get());
    }
    
}
