
public class Gecko {
    private static String str = "Hello";
    private final String name;
    private int age;
    private int energy = 100;

    public Gecko(){
        this.name = "Unknown";
    }

    public Gecko(String name_input){
        this.name = name_input;
        System.out.println("Hello " + this.name + "!");
    }

    public Gecko(String name_input, int age){
        this.name = name_input;
        this.age = age;
    }

    public String getName(){
        return this.name;
    }

    public void setAge(int age_input){
        this.age = age_input;
    }

    public int getAge(){
        return this.age;
    }

    public void status(){
        switch (this.age){
            case 0:
                System.out.println("Unborn Gecko");
                break;
            case 1:
            case 2:
                System.out.println("Baby Gecko");
                break;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                System.out.println("Adult Gecko");
                break;
            case 11:
            case 12:
            case 13:
                System.out.println("Old Gecko");
                break;
            default:
                System.out.println("Impossible Gecko");
                break;
        }
    }

    public void hello(Object user_input){
        if (user_input instanceof String){
            System.out.println("Hello " + user_input + ", I'm " + this.name + "!");
        }

        if(user_input instanceof Integer){
            int i = 0;
            int nbr = (Integer) user_input;
            while (i < nbr){
                System.out.println("Hello, I'm " + this.name + "!");
                i++;
            }
        }
    }

    public void eat(String input_eat){
        if (input_eat.equals("Meat")){
            System.out.println("Yummy!");
            if (this.energy < 100){
                this.energy += 10;
            }
        } else if (input_eat.equals("Vegetable")) {
            System.out.println("Erk!");
            if (this.energy > 0){
                this.energy -= 10;
            }
        }else {
            System.out.println("I can't eat this!");
        }
    }

    public void setEnergy(int set_energy){
        this.energy = set_energy;
    }

    public int getEnergy(){
        return this.energy;
    }

    public void work(){
        if (this.energy >= 25){
            this.energy -= 9;
            System.out.println("I'm working T.T");
        }else{
            this.energy += 50;
            System.out.println("Heyyy I'm too sleepy, better take a nap!");
        }
    }

    public void fraternize(Object obj){
        if (obj instanceof Gecko){
            if (getEnergy()>=30 && ((Gecko) obj).getEnergy()>30){
                setEnergy(getEnergy()-30);
                ((Gecko) obj).setEnergy(((Gecko) obj).getEnergy() - 30);
                System.out.println("I'm going to drink with "+ ((Gecko) obj).getName()+"!" );
                System.out.println("I'm going to drink with "+getName()+"!");
            }
            else if (getEnergy()<30 && ((Gecko) obj).getEnergy()>30){
                System.out.println("Sorry "+ ((Gecko) obj).getName()+", I'm too tired to go out tonight.");
                System.out.println("Oh! That's too bad, another time then!");
            }
            else if(((Gecko) obj).getEnergy()<30 && getEnergy()>30){
                System.out.println("Sorry "+getName()+", I'm too tired to go out tonight.");
                System.out.println("Oh! That's too bad, another time then!");
            }else{
                System.out.println("Not today!");
                System.out.println("Not today!");
            }
        }else if (obj instanceof Snake) {
            Snake snake = (Snake) obj;
            if (this.energy >= 10) {
                System.out.println("LET'S RUN AWAY!!!");
                this.energy = 0;
            } else {
                System.out.println("...");
            }
        }
    }
}
