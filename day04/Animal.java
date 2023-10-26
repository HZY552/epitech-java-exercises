public class Animal {
    protected enum Type { MAMMAL, FISH, BIRD }

    protected String name;
    protected int legs;
    protected Type type;
    private static int numberOfAnimals;
    private static int numberOfMammals;
    private static int numberOfFish;
    private static int numberOfBirds;

    protected Animal(String name, int legs, Type type) {
        this.name = name;
        this.legs = legs;
        this.type = type;
        numberOfAnimals++;
        addTypeCount();
        System.out.println("My name is " + name + " and I am a " + getTypeAsString() + "!");
    }

    public static int getNumberOfAnimals(){
        if (numberOfAnimals > 1){
            System.out.println("There are currently "+numberOfAnimals+" animals in our world.");
        }else{
            System.out.println("There is currently "+numberOfAnimals+" animals in our world.");
        }

        return numberOfAnimals;
    }

    public static int getNumberOfMammals(){
        if (numberOfMammals >1 || numberOfMammals == 0){
            System.out.println("There are currently "+numberOfMammals+" mammals in our world.");
        }else{
            System.out.println("There is currently "+numberOfMammals+" mammal in our world.");
        }

        return numberOfMammals;
    }

    public static int getNumberOfFish(){
        if (numberOfFish >1 || numberOfFish == 0){
            System.out.println("There are currently "+numberOfFish+" fish in our world.");
        }else{
            System.out.println("There is currently "+numberOfFish+" fish in our world.");
        }
        return numberOfFish;
    }

    public static int getNumberOfBirds(){
        if (numberOfBirds >1 || numberOfBirds == 0){
            System.out.println("There are currently "+numberOfBirds+" birds in our world.");
        }else{
            System.out.println("There is currently "+numberOfBirds+" bird in our world.");
        }
        return numberOfBirds;
    }
    public String getName() {
        return name;
    }

    public int getLegs() {
        return legs;
    }

    public String getType() {
        return getTypeAsString();
    }

    private String getTypeAsString() {
        switch (type) {
            case MAMMAL:
                return "mammal";
            case FISH:
                return "fish";
            case BIRD:
                return "bird";
            default:
                return "unknown";
        }
    }

    public void addTypeCount(){
        switch (type){
            case MAMMAL:
                numberOfMammals++;
                break;
            case FISH:
                numberOfFish++;
                break;
            case BIRD:
                numberOfBirds++;
                break;
            default:
                break;
        }
    }

}
