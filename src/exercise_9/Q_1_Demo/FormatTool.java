package exercise_9.Q_1_Demo;

public class FormatTool {
    public String cleanText(String input){
        return input.trim();
    }
}
class Document{
    String text;
    public Document(String text){
        this.text = text;
    }
    public void printFormatted(FormatTool ft){
        String clean = ft.cleanText(this.text);
        System.out.println(clean);
    }
}

//Dependancy <<usage>>
