package exercise_10.Q_1_Demo;

public class Exception_catcching {
    public static void main (String[] args){
        int age = 17;
        if(age<18){
            throw new ArithmeticException("the age is below 18 ");
        }
        try{
            int[] numbers = {1,2,3};
            System.out.println(numbers[4]);
            int result = 10/0;
        }catch(ArithmeticException e){
            System.out.println("there is an arithmetic exception");
        }catch(ArrayIndexOutOfBoundsException  e){
            System.out.println("the array is out of the index");
        }
        catch (Exception e){
            System.out.println("Something went wrong");
        }
        finally{
            System.out.println("the 'try catch' is finished");
        }
    }
}
