package planet.moon;

import planet.Mars;

public class Phobos {

    private Mars planet_mars;
    private String landingSite;

    public Phobos(String str){
        landingSite = str;
        System.out.println("No planet given.");
    }

    public Phobos(Mars mars,String str){
        System.out.println("Phobos placed in orbit.");
        planet_mars = mars;
        landingSite = str;
    }

    public Mars getMars() {
        return planet_mars;
    }

    public String getLandingSite(){
        return landingSite;
    }

    
}
