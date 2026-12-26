package exercise_10.Q_2_Data_sanitizer;
import java.util.*;
import java.lang.*;
import java.io.*;
import java.math.*;

public class Test {
    public static void main(String[] args){
        List<DataPacket<Integer>> datapackets1 = new ArrayList<>();
        List<DataPacket<Double>> dataPackets2 = new ArrayList<>();
        datapackets1.add(new DataPacket<Integer>(123, "7yr7qunfiam"));
        datapackets1.add(new DataPacket<Integer>(758, "2u8fwjuinfw"));
        datapackets1.add(new DataPacket<Integer>(262, "8jwufiu93jj"));
        datapackets1.add(new DataPacket<Integer>(322, "833wj8jw3jw"));

        dataPackets2.add(new DataPacket<Double>(243.0, "rhh87whf7hu"));
        dataPackets2.add(new DataPacket<Double>(989.0, "rhfq88jqfhu"));
        dataPackets2.add(new DataPacket<Double>(998.0,  "rh8q2j8jhu"));
        dataPackets2.add(new DataPacket<Double>(899.0, "rhh87e2dhnu"));

        Map<String,  Number> Registry = new HashMap<>();
        for(DataPacket<Integer> item : datapackets1 ){
            if(NumericSanitizer.isSafe(item,300,1000)){
                Registry.put(item.get_sourceId(), item.get_value());
            }
        }
        for(DataPacket<Double> item : dataPackets2 ){
            if(NumericSanitizer.isSafe(item,300.0,1000.0)){
                Registry.put(item.get_sourceId(), item.get_value());
            }
        }
        // Displaying the final registry here
        for(String i: Registry.keySet()){
            System.out.println("the safe values out of all the provided data packets with there sourceID " + i + " is " + Registry.get(i));
        }


    }
}
