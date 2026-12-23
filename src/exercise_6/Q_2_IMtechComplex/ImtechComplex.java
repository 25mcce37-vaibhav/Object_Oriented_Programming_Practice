package exercise_6.Q_2_IMtechComplex;
import java.util.*;

public class ImtechComplex implements ImtechNumber{
    private double real;
    private double  imag;
    double getMag(){
        return Math.sqrt((Math.pow(real,2)) + (Math.pow(imag,2)));
    }
    double getreal(){
        return this.real;
    }
    double getimag(){
        return this.imag;
    }
    public ImtechComplex(double real , double imag){
        this.real = real;
        this.imag = imag;
    }
    @Override
    public String toString(){
        if(imag < 0){
            return real + " - " + Math.abs(imag) + "i";
        }
        return real + " + " + imag + "i";
    }
    @Override
    public boolean equalsTo(Object num){
        if(num instanceof ImtechInteger){
            return this.imag ==0 && this.real == (double)((ImtechInteger)num).num;
        }
        else if(num instanceof ImtechComplex){
            return this.imag == ((ImtechComplex)num).getimag() && this.real == ((ImtechComplex)num).getreal();
        }
        else{
            throw new IllegalArgumentException("give only correct inputs");
        }
    }
    @Override
    public int compareTo(Object num ){
        if(num instanceof ImtechInteger){
            if((double)((ImtechInteger)num).num > this.getMag()){
                return -1;
            }
            else if((double)((ImtechInteger)num).num == this.getMag()){
                return 0;
            }
            else{
                return 1;
            }
        }
        else if(num instanceof ImtechComplex){
            if(((ImtechComplex)num).getMag() > this.getMag()){
                return -1;
            }
            else if(((ImtechComplex)num).getMag() == this.getMag()){
                return 0;
            }
            else{
                return 1;
            }
        }
        else{
            throw new IllegalArgumentException("enter proper arguments objects which are implementation of ImtechNumber");
        }
    }
    @Override
    public ImtechNumber addTo(Object num){
        if(num instanceof ImtechInteger){
            return new ImtechComplex(this.real + (double)((ImtechInteger)num).num , this.imag);
        }
        else if(num instanceof ImtechComplex){
            return new ImtechComplex(this.real + ((ImtechComplex)num).getreal() , this.imag + ((ImtechComplex)num).getimag());
        }
        else{
            throw new IllegalArgumentException("input objects  should be correct");
        }
    }
    @Override
    public ImtechNumber subFrom(Object num){
        if(num instanceof ImtechInteger){
            return new ImtechComplex( (double)((ImtechInteger)num).num- this.real, this.imag);
        }
        else if(num instanceof ImtechComplex){
            return new ImtechComplex( ((ImtechComplex)num).getreal()- this.real ,((ImtechComplex)num).getimag() - this.imag);
        }
        else{
            throw new IllegalArgumentException("input objects  should be correct");
        }
    }
    @Override
    public ImtechNumber multWith(Object num){
        if(num instanceof ImtechInteger){
            return new ImtechComplex(this.real * ((ImtechInteger)num).num , this.imag * ((ImtechInteger)num).num);
        }
        else if(num instanceof ImtechComplex){
            ImtechComplex c = (ImtechComplex)num;
            double i = c.getimag();
            double r = c.getreal();
            return new ImtechComplex(real*r - imag*i, real*i + imag*r);
        }
        else{
            throw new IllegalArgumentException("inpur objects should be corrected");
        }
    }
    @Override
    public ImtechNumber divideBy(Object num){
        if(num instanceof ImtechInteger){
            return new ImtechComplex(real/((ImtechInteger)num).num , imag/((ImtechInteger)num).num);
        }
        else if(num instanceof ImtechComplex){
            ImtechComplex c = (ImtechComplex)num;
            double r = c.getreal();
            double i = c.getimag();
            double denominator = r*r + i*i;
            if(denominator == 0){
                throw new ArithmeticException("division by zero is not possible");
            }
            double new_real = (real*r  + imag*i)/denominator;
            double new_imag = (r*imag - real*i)/denominator;
            return new ImtechComplex(new_real,new_imag);
        }
        else{
            throw new IllegalArgumentException("the object entered as argument should be of the superclass IMtechNumber");
        }
    }




}
