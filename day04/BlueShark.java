public class BlueShark extends Shark{
    protected BlueShark(String name) {
        super(name);
    }

    @Override
    public boolean canEat(Animal animal){
        if (animal.getType().equals("fish")){
            return true;
        }
        return false;
    }
}
