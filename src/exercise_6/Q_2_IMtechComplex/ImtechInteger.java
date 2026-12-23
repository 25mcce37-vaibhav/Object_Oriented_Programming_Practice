package exercise_6.Q_2_IMtechComplex;

public class ImtechInteger implements ImtechNumber{
    int num;
    int num_digits;
    boolean is_prime;
    public ImtechInteger(int num){
        this.num = num;
        this.num_digits = calc_digits(num);
        this.is_prime = isPrime();
    }
    public int calc_digits(int num){
        int number = 0;
        int temp = num;
        while(temp>=1){
            temp = temp/10;
            number++;
        }
        return number;
    }

    public boolean isPrime(){
        if(num<=1){
            return false;
        }
        for(int i =2; i<num/2;i++){
            if(num%i==0){
                return false;
            }
        }
        return true;
    }
    public int getDigit(int dnum){
        int temp = num;
        int result = -1;
        if(dnum<num_digits && dnum>=0){
            for (int i = 0; i <= dnum; i++) {
                result = temp%10 ;
                temp = temp/10;
            }
        }
        return result;
    }
    public ImtechInteger(ImtechInteger ii){
        this.num = ii.num;
        this.num_digits = ii.num_digits;
    }
    @Override
    public String toString(){
        return String.valueOf(num);
    }
    @Override
    public int compareTo(Object num){
        double other;
        if(num instanceof ImtechInteger){
            other = ((ImtechInteger)num).num;
        }
        else if(num instanceof ImtechComplex){
            other = ((ImtechComplex)num).getMag();
        }
        else{
            throw new IllegalArgumentException("Invalid number");
        }

        return Double.compare(Math.abs(other),Math.abs(this.num));
    }
    @Override
    public boolean equalsTo(Object obj){
        if(obj instanceof ImtechInteger){
            return num == ((ImtechInteger) obj).num;
        }
        else if(obj instanceof ImtechComplex){
            return num==((ImtechComplex)obj).getreal() && ((ImtechComplex)obj).getimag()==0;
        }
        else{
            return false;
        }
    }
    @Override
    public ImtechNumber addTo(Object num){
        if(num instanceof ImtechInteger){
            return new ImtechInteger(this.num + ((ImtechInteger)num).num);
        }
        if(num instanceof ImtechComplex){
            return new ImtechComplex(((ImtechComplex)num).getreal() + (double)this.num , ((ImtechComplex)num).getimag());
        }
        else{
            return null;
        }
    }
    @Override
    public ImtechNumber subFrom(Object num){
        if(num instanceof ImtechInteger){
            return new ImtechInteger(this.num  -  ((ImtechInteger)num).num);
        }
        if(num instanceof ImtechComplex){
            return new ImtechComplex(((ImtechComplex)num).getreal() - (double)this.num , ((ImtechComplex)num).getimag());
        }
        else{
            return null;
        }
    }
    @Override
    public ImtechNumber multWith(Object num){
        if(num instanceof ImtechInteger){
            return new ImtechInteger(((ImtechInteger)num).num * this.num);
        }
        if(num instanceof ImtechComplex){
            return new ImtechComplex(((ImtechComplex)num).getreal() * (double)this.num,((ImtechComplex)num).getimag()*(double)this.num);
        }
        else{
            return null;
        }
    }
    @Override
    public ImtechNumber divideBy(Object num){
        if(num instanceof ImtechInteger){
            int value = ((ImtechInteger)num).num;
            if(value ==0){
                throw new ArithmeticException("division by zero");
            }
            return new ImtechInteger(this.num/value );
        }
        if(num instanceof ImtechComplex){
            ImtechComplex c = (ImtechComplex)num;
            double denominator = c.getreal()*c.getreal() + c.getimag() * c.getimag();
            if(denominator ==0){
                throw new ArithmeticException("Division by Zero");
            }

            double real = (this.num*c.getreal())/denominator;
            double imag = -(this.num*c.getimag())/denominator;

            return new ImtechComplex(real , imag);
        }
        throw new IllegalArgumentException("Invalid number");
    }
}
