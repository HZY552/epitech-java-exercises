public class GreatWhite extends Shark{
    protected GreatWhite(String name) {
        super(name);
    }

    @Override
    public boolean canEat(Animal animal){
        if (animal instanceof Canary){
            System.out.println(super.name+": Next time you try to give me that to eat, I'll eat you instead.");
            return false;
        }

        return true;
    }

    @Override
    public void eat(Animal animal){
        if (canEat(animal)){
            if (animal instanceof Shark){
                System.out.println(name + ": The best meal one could wish for.");
            }else{
                System.out.println(name + " ate a "+animal.getType()+" named " + animal.getName());
            }

        }else{
            System.out.println(name + ": It's not worth my time.");
        }
    }


}
