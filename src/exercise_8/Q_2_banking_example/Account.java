package exercise_8.Q_2_banking_example;

import java.lang.*;
import java.math.*;
public abstract class Account {
    long Account_no;
    public Account(long account_no){
        this.Account_no = account_no;
    }
    public void deposit(BigDecimal amount){
        System.out.println(amount +"rs has been credited to your account");
    }
}

