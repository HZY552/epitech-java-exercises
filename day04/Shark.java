import java.util.Objects;

public class Shark extends Animal{
    private boolean frenzy = false;
    protected Shark(String name) {
        super(name, 0, Type.FISH);
        System.out.println("A KILLER IS BORN!");
    }

    public void smellBlood(boolean isblood){
        this.frenzy = isblood;
    }

    public void status(){
        if (frenzy){
            System.out.println(name + " is smelling blood and wants to kill.");
        }else{
            System.out.println(name + " is swimming peacefully");
        }
    }

    public boolean canEat(Animal animal){
        if (!animal.getName().equals(name)){
            return true;
        }
        return false;
    }

    public void eat(Animal animal){

        if (canEat(animal)){
            System.out.println(name + " ate a "+animal.getType()+" named " + animal.getName());
            this.frenzy = false;
        }else{
            System.out.println(name + ": It's not worth my time.");
        }
    }
}
