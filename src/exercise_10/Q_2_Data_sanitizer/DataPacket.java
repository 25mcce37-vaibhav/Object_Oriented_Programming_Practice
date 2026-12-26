package exercise_10.Q_2_Data_sanitizer;

public class DataPacket<T> {
    private  T value;
    private String sourceId;
    public DataPacket(T value, String sourceId){
        this.value = value;
        this.sourceId =  sourceId;
    }
    public T get_value(){
        return this.value;
    }
    public String get_sourceId(){
        return sourceId;
    }
    public void set_value(T value){
        this.value =  value;
    }
    public void set_sourceId(String sourceId){
        this.sourceId = sourceId;
    }
}
