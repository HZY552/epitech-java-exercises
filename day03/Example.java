import chocolate.*;
import planet.*;
import planet.Mars;

public class Example {

    public static void main(String[] args){
        planet.Mars planet_mars = new planet.Mars("ll");
        chocolate.Mars chocolate_mars = new chocolate.Mars();

        Astronaut astronaut = new Astronaut("Gagarin");
        astronaut.doActions();
    }
}
