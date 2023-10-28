public abstract class RadScorpion extends Monster{

    private static int id = 1;
    protected RadScorpion() {
        super("RadScorpion #" + id, 80, 50);
        System.out.println(this.getName() + ": Crrr!");
        id ++;
    }

    @Override
    public boolean attack(Fighter fighter) {
        if (fighter instanceof AssaultTerminator){
            this.damage = 50;
        }else {
            this.damage = 25;
        }

        this.apcost = 8;
        return super.attack(fighter);
    }
}
