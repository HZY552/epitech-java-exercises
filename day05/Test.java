public class Test {

    public static void main(String[] args){
        Weapon weapon = new Weapon("ss",14,15,true) {
            @Override
            public void attack() {
                System.out.println("attack");
            }
        };

        weapon.attack();
    }
}
