package chocolate;

public class Mars {
    private static int nbr = 0;
    private int id;

    public Mars(){
        this.id = nbr;
        nbr++;
    }

    public int getId(){return this.id;}

}
