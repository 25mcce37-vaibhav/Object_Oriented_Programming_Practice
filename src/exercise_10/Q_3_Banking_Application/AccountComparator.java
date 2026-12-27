package exercise_10.Q_3_Banking_Application;

import exercise_8.Q_2_banking_example.*;

import java.util.Comparator;

public class AccountComparator implements Comparator<Account> {
    @Override
    public int compare(Account a, Account b){
        return a.get_balance().compareTo(b.get_balance());
    }
}
