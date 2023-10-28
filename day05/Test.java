public class Test {

    public static void main(String[] args){
        PowerFist powerFist = new PowerFist();

        powerFist.attack();
        System.out.println(powerFist.getDamage());

        PlasmaRifle plasmaRifle = new PlasmaRifle();
        plasmaRifle.attack();
        System.out.println(powerFist.getDamage());
    }
}
