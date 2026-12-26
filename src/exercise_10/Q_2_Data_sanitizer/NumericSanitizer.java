package exercise_10.Q_2_Data_sanitizer;

import java.util.Comparator;

public class NumericSanitizer{
    public static <N extends Number & Comparable<N>> boolean isSafe(DataPacket<N> packet, N min , N max){
        N value = packet.get_value();
        boolean above_minimum = value.compareTo(min) >=0; //compareTo returns negative when current value is smaller,zero when both values are equal,
        boolean below_maximum = value.compareTo(max) <=0;// compareTo returns positive when current value is higher
        return above_minimum && below_maximum;
    }
}
