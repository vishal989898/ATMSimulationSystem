package org.example;

import java.util.Scanner;

public class ATM {

    private int balance;
    public ATM(int initialBalance){
        this.balance=initialBalance;

    }
    public int getBalance(){
        return this.balance;
    }
    public boolean withdraw(int amount){
        if(amount >this.balance){
            return false;
        }
        this.balance -=amount;
        return true;
    }
    public void deposit(int amount){
        this.balance+=amount;

    }
    public static void main(String[] args) {
            ATM atm=new ATM(1000);
        Scanner sc=new Scanner(System.in);

            while(true){
                System.out.println("1. View Balance");
                System.out.println("2. Cash Withdraw ");
                System.out.println("3. Deposit Balance");
                System.out.println("4. Exit");

                System.out.println("Enter Your Choice");
                int choice = sc.nextInt();
                switch (choice){
                    case 1:
                        System.out.println("Your Balance is :" +atm.getBalance());
                        break;
                    case 2:
                        System.out.println("Enter the Amount to Withdraw : ");
                        int withdrawAmt=sc.nextInt();
                        boolean success=atm.withdraw(withdrawAmt);
                        if (success){
                            System.out.println("Withdraw Successfull");
                        }else {
                            System.out.println("Insufficient Balance.....");
                        }
                        break;
                    case 3:
                        System.out.println("Enter the Amount to deposit : ");
                        int depositAmt=sc.nextInt();
                        atm.deposit(depositAmt);
                        System.out.println("Deposit Successfull.....");
                        break;
                    case  4:
                        System.out.println("thanks for using out Bank ATM Service...");
                        System.exit(0);
                        break;
                    default:
                        System.out.println("Invalid choice");

                }


            }
    }
}
