package ex_02;

public class Gecko {

    private static String str = "Hello";
    public String name = null;

    public Gecko() {
        name = "Unknown";
        System.out.println(str + "!");
    }

    public Gecko(String name_input){
        name = name_input;
        System.out.println(str + " " + name + "!");
    }

}
