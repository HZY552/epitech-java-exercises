package Factory;

public class GiftPaper {
    protected Toy toy;

    public void wrap(Toy set_toy){
        this.toy = set_toy;
    }

    public Toy unwrap(){
        Toy unwrappedToy = this.toy;
        this.toy = null;
        return unwrappedToy;
    }

}