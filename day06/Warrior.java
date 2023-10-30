public class Warrior extends Character{


    public Warrior(String name) {
        super(name, "Warrior");

        super.life = 100;
        super.strength = 10;
        super.agility = 8;
        super.wit = 3;

        System.out.println(super.getName() + ": My name will go down in history!");
    }

    @Override
    public void attack(String weapon) {
        System.out.println(super.getName() + ": Rrrrrrrrr....");
        if (weapon.equals("hammer") || weapon.equals("sword")){
            System.out.println(super.getName() + ": I'll crush you with my " + weapon +"!");
        }
    }
}
