import planet.Mars;

public class Astronaut {
    private static int Next_id = 0;
    private String name;
    private int snacks = 0;
    private String destination = null;
    private int id;

    public Astronaut(String name){
        this.id = Next_id;
        Next_id++;
        this.name = name;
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

    public void doActions(){
        System.out.println(name+": Nothing to do.");
    }

    public void doActions(Object obj){
        if (obj instanceof planet.Mars){
            destination = ((Mars) obj).getLandingSite();
            if (destination == null){
                snacks += 1;
                System.out.println(name+": I may have done nothing, but I have "+snacks+" Mars to eat at least!");
            }else{
                System.out.println(name+": Started a mission!");
            }
        }

        if (obj instanceof chocolate.Mars){
            System.out.println(name+": Thanks for this mars number " + ((chocolate.Mars) obj).getId());
        }
    }
}

