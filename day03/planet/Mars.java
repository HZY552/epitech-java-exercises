package planet;

public class Mars {
    private static int nbr = 0;
    private int id;
    private String landingSite;

    public Mars(String lag){
        this.id = nbr;
        this.landingSite = lag;
        nbr++;
    }


    public int getId(){return this.id;}
    public String getLandingSite(){
        return landingSite;
    }
}
