public class PowerFist extends Weapon {
    PowerFist() {
        super("Power Fist", 8, 50, true);
    }

    @Override
    public void attack() {
        System.out.println("SBAM");
    }
}
