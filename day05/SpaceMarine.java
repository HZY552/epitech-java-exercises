abstract class SpaceMarine extends Unit{

    protected Weapon weapon = null;
    protected SpaceMarine(String name, int hp, int ap) {
        super(name, hp, ap);
    }

    public Weapon getWeapon() {
        return weapon;
    }

    @Override
    public boolean equip(Weapon newWeapon) {
        if (weapon == null){
            weapon = newWeapon;
            System.out.println(name + " has been equipped with a " + newWeapon.getName() + ".");
            return true;
        }else{
            System.out.println("Weapon is already equipped by another SpaceMarine.");
            return false;
        }
    }

    @Override
    public boolean attack(Fighter fighter) {
        if (this.weapon == null){
            System.out.println(name + ": Hey, this is crazy. I'm not going to fight this empty-handed.");
            return false;
        }

        if (this.weapon.getMelee() && !moveCloseTo(fighter)){
            System.out.println(name + ": I'm too far away from " + fighter.getName() + ".");
            return false;
        }

        if (this.getAp() >= weapon.apcost){
            ap -= weapon.getApcost();
            weapon.attack();
            fighter.receiveDamage(weapon.getDamage());
            return true;
        }else{
            System.out.println(name + ": Not enough AP to attack with " + weapon.getName() + ".");
            return false;
        }
    }

    @Override
    public void recoverAP() {
        ap += 9;
        if (ap > 50){
            ap = 50;
        }
    }

    @Override
    public boolean moveCloseTo(Fighter fighter) {
        if (weapon.getMelee() && weapon.getMelee()){
            return super.moveCloseTo(fighter);
        }else{
            return false;
        }
    }
}
