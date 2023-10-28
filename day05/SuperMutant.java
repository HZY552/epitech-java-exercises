public abstract class SuperMutant extends Monster{
    private static int id = 1;
    protected SuperMutant() {
        super("Roaarrr #" + id , 170, 20);
        id ++;
    }

    @Override
    public boolean attack(Fighter fighter) {
        damage = 60;
        apcost = 20;
        return super.attack(fighter);
    }

    @Override
    public void recoverAP() {
        super.recoverAP();
        if (hp < 170){
            hp += 10;
            if (hp > 170){
                hp = 170;
            }
        }
    }
}
