

public class Gecko {
    private static String str = "Hello";
    private final String name;

    public Gecko(){
        this.name = "Unknown";
        System.out.println(str + "!");
    }

    public Gecko(String name_input){
        this.name = name_input;
        System.out.println(str + " " + this.name + "!");
    }

    public String getName(){
        return this.name;
    }
}
