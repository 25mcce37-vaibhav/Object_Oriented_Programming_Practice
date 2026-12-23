package exercise_8.Q_2_banking_example;

import java.math.BigDecimal;

public class test {
    public static void main(String[] args){
        BankingAppWithdrawalService ws = new BankingAppWithdrawalService();
        long number1 = 1940902;
        CurrentAccount ca =  new CurrentAccount(number1);
        BigDecimal bg =  new BigDecimal(1000);
        ca.deposit(bg);
        BigDecimal bg1 = new BigDecimal(2000);
        ca.withdraw(bg1,ws);
        long accountno = 1538385;
        SavingsAccount sa = new SavingsAccount(accountno);
        sa.deposit(bg);
        sa.withdraw(bg1,ws);
        FixedTermDepositAccount ftd = new FixedTermDepositAccount(accountno);
        ftd.deposit(bg);

    }
}
