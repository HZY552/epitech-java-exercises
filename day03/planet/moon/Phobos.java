package planet.moon;

import planet.Mars;

public class Phobos {

    private Mars mars;
    private String landingSite;

    public Phobos(String str){
        landingSite = str;
        System.out.println("No planet given.");
    }

    public Phobos(Mars mars,String str){
        System.out.println("Phobos placed in orbit.");
        this.mars = mars;
        landingSite = str;
    }

    public Mars getMars() {
        return mars;
    }

    public String getLandingSite(){
        return landingSite;
    }

    
}
