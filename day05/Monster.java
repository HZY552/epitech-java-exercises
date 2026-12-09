abstract class Monster extends Unit{

    protected int damage;
    protected int apcost;
    protected Monster(String name, int hp, int ap) {
        super(name, hp, ap);
        this.damage = 0;
        this.apcost = 0;
    }

    public int getDamage() {
        return damage;
    }

    public int getApcost() {
        return apcost;
    }

    @Override
    public boolean equip(Weapon weapon) {
        System.out.println("Monsters are proud and fight with their own bodies.");
        return false;
    }

    @Override
    public boolean attack(Fighter fighter) {
        if(!moveCloseTo(fighter)){
            System.out.println(name + ": I'm too far away from " + fighter.getName());
            return false;
        }else {
            if (ap >= getApcost()){
                System.out.println(name + " attacks " + fighter.getName());
                ap -= apcost;
                fighter.receiveDamage(damage);
                return true;
            }else{
                System.out.println(name + ": Not enough AP to attack.");
                return false;
            }
        }
    }
}
