package exercise_10.Q_3_Banking_Application;

import exercise_8.Q_2_banking_example.*;

import java.util.*;
import java.io.*;
import java.math.*;
import java.lang.*;

public class test {
    public static void main(String[]  args){
        List<Account> listofacc = new ArrayList<>();
        Account acc1 = new SavingsAccount((long)487482892,new BigDecimal(1000));
        Account acc2 = new SavingsAccount((long)782418998,new BigDecimal(1200));
        Account acc3 = new SavingsAccount((long)782418998,new BigDecimal(1200));
        Account acc4 = new CurrentAccount((long)367889043, new BigDecimal(990));
        Account acc5 = new CurrentAccount((long)678934823,new BigDecimal(2100));
        Account acc6 = new FixedTermDepositAccount((long)463778217, new BigDecimal(1600));
        AccountComparator Ac = new AccountComparator();
        List<Account> list1 = new ArrayList<>();
        list1.add(acc1);
        list1.add(acc2);
        list1.add(acc3);
        list1.add(acc4);
        list1.add(acc5);
        list1.add(acc6);
        for(Account item : list1){
            System.out.println("Account number=  " + (int)item.get_Accountno() + " balance= " + item.get_balance());
        }
        System.out.println("--------------------------------------------------------------------------------");
        for(int i =1;i<list1.size();i++){
            for(int j =0;j<i;j++){
                if(Ac.compare(list1.get(i),list1.get(j)) == -1  ){
                    Collections.swap(list1,i,j);
                }
            }
        }
        for(Account item : list1){
            System.out.println("Account number=  " + (int)item.get_Accountno() + " balance= " + item.get_balance());
        }
    }
}
