package exercise_6.Q_2_IMtechComplex;

public interface ImtechNumber {
    @Override
    public String toString();
    public boolean equalsTo(Object num);
    public int compareTo(Object num);
    public ImtechNumber addTo(Object num);
    public ImtechNumber subFrom(Object num);
    public ImtechNumber multWith(Object num);
    public ImtechNumber divideBy(Object num);

}
