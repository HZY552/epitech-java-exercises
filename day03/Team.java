import java.util.ArrayList;

public class Team {

    private String name;
    private final ArrayList<Astronaut> arrayTeams = new ArrayList<>();

    public Team(String n){
        name = n;
    }

    public String getName(){
        return name;
    }

    public void add(Astronaut astronaut){
        arrayTeams.add(astronaut);
    }

    public int countMembers(){
        return arrayTeams.size();
    }

    public void showMembers(){
        StringBuilder res = new StringBuilder(getName() + ":");
        for (int i = 0;i < countMembers();i++){
            Astronaut name = (Astronaut) arrayTeams.get(i);
            res.append(" ").append(name.getName()).append("on mission,");
        }
        int lastCommaIndex = res.lastIndexOf(",");
        String before = res.substring(0,lastCommaIndex);
        String after = res.substring(lastCommaIndex+1);
        String result = before + "." + after;
        System.out.println(result);
    }

    public void remove(Astronaut item){
        arrayTeams.remove(item);
    }

    public void doActions(){
        System.out.println(getName() + ": Nothing to do.");
    }

    public void doActions(Object object){
        for (Astronaut astronaut : arrayTeams) {
            astronaut.doActions(object);
        }
    }
}
