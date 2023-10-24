package ex_04;
public class Gecko {
    private static String str = "Hello";
    private final String name;
    private int age;

    public Gecko(){
        this.name = "Unknown";
        System.out.println(str + "!");
    }

    public Gecko(String name_input){
        this.name = name_input;
        System.out.println(str + " " + this.name + "!");
    }

    public Gecko(String name_input, int age){
        this.name = name_input;
        this.age = age;
        System.out.println(str + " " + this.name + "!");
    }

    public String getName(){
        return this.name;
    }

    public void setAge(int age_input){
        this.age = age_input;
    }

    public int getAge(){
        return this.age;
    }

    public void status(){
        switch (this.age){
            case 0:
                System.out.println("Unborn Gecko \n");
                break;
            case 1:
            case 2:
                System.out.println("Baby Gecko \n");
                break;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                System.out.println("Adult Gecko \n");
                break;
            case 11:
            case 12:
            case 13:
                System.out.println("Old Gecko \n");
                break;
            default:
                System.out.println("Impossible Gecko \n");
                break;
        }
    }
}
