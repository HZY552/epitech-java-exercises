public abstract class AssaultTerminator extends SpaceMarine{
    protected AssaultTerminator(String name) {
        super(name, 150, 30);
        equip(new PowerFist());
    }

    @Override
    public void receiveDamage(int damage) {

        int newDamage = Math.max(damage - 3,1);
        super.receiveDamage(newDamage);

    }
}
