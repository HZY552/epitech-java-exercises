public class Mage extends Character{
    public Mage(String name) {
        super(name, "Mage");
        super.life = 70;
        super.strength = 3;
        super.agility = 10;
        super.wit = 10;

        System.out.println(super.getName() + ":  May the gods be with me.");
    }

    @Override
    public void attack(String weapon) {
        System.out.println(super.getName() + ": Rrrrrrrrr....");
        if (weapon.equals("magic") || weapon.equals("wand")){
            System.out.println(super.getName() + ": Feel the power of my " + weapon + "!");
        }
    }
}
