public class Example {

    public static void main(String[] args) {
        Animal test = new Animal("test", 4, Animal.Type.BIRD);
        Animal isidore = new Animal("Isidore", 4, Animal.Type.MAMMAL);
        Animal isidore1 = new Animal("Isidore", 4, Animal.Type.MAMMAL);
        System.out.println(isidore.getNumberOfAnimals());
        System.out.println(test.getNumberOfMammals());
        System.out.println(isidore.getName() + " has " + isidore.getLegs() + " legs and is a " + isidore.getType() + ".");
    }
}
