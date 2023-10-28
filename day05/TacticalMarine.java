public abstract class TacticalMarine extends SpaceMarine{
    protected TacticalMarine(String name) {
        super(name, 100, 20);
        equip(new PowerFist());
    }

    @Override
    public void recoverAP() {
        ap += 12;
        if (ap > 50){
            ap = 50;
        }
    }
}
