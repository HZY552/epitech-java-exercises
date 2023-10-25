public class Astronaut {
    private static int Next_id = 0;
    private String name;
    private int snacks = 0;
    private String destination = null;
    private int id;

    public Astronaut(String name){
        this.id = Next_id;
        Next_id++;
        System.out.println(name + " ready for launch!");
    }

    public int getId(){
        return id;
    }

    public String getDestination(){
        return destination;
    }

    public String getName(){
        return name;
    }

    public int getSnacks(){
        return snacks;
    }
}
