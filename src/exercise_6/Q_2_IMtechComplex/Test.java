package exercise_6.Q_2_IMtechComplex;

public class Test {
    public static void main(String[] args){
        ImtechInteger int1 = new ImtechInteger(10);
        ImtechComplex comp1 = new ImtechComplex(1,3);
        ImtechInteger int2 = new ImtechInteger(12);
        ImtechComplex comp2 = new ImtechComplex(3,1);
        System.out.println("Details of int1 : ");
        System.out.println("1. number of digits - " + int1.num_digits);
        System.out.println("2.is it prime or not - " + int1.is_prime);
        System.out.println("3. the digit ar position 1 is - " + int1.getDigit(1));
        System.out.println("4.is it equal to int2 - " + int1.equalsTo(int2));
        System.out.println("5. is it equal to comp2 - " + int1.equalsTo(comp2));
        System.out.println("6.  comparision to intt 2- " + int1.compareTo(int2));
        System.out.println("7. add int2 and  comp1 to int1 and there respective solutions -  " +  (int1.addTo(int2)).toString() + "   " + (int2.addTo(comp1)).toString());
        System.out.println("8. sub int1 from int2 and  comp1 and their respective solutions -  " +  (int1.subFrom(int2)).toString() + "   " + (int2.subFrom(comp1)).toString());
        System.out.println("9. multiply int2 and  comp1 to int1 and there respective solutions -  " +  (int1.multWith(int2)).toString() + "   " + (int2.multWith(comp1)).toString());
        System.out.println("10. divide int1 by int2 and  comp1  and there respective solutions -  " +  (int1.divideBy(int2)).toString() +  "   " + (int2.divideBy(comp1)).toString());
    }
}
