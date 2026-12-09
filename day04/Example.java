public class Example {


    public static void main(String[] args) {
        Cat cat = new Cat("titi","red");
        Canary canary = new Canary("canary");
        Shark shark = new Shark("shark");

        GreatWhite greatWhite = new GreatWhite("greatWhite");
        greatWhite.eat(cat);

        BlueShark blueShark = new BlueShark("blueShark");
        blueShark.eat(shark);
    }
}
